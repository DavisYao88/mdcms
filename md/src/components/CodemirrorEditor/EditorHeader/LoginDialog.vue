<script setup lang="ts">
import { toTypedSchema } from '@vee-validate/yup'
import { useStorage } from '@vueuse/core'
import { Field, Form } from 'vee-validate'
import { ref } from 'vue'
import * as yup from 'yup'
import { getCodeImg, login } from '@/api/index'
import type { LoginForm } from '@/types/user'
import { toast } from '@/utils/toast'

const props = defineProps({
  visible: {
    type: Boolean,
    default: false,
  },
})

const emit = defineEmits([`close`, `loginSuccess`])
function onUpdate(val: boolean) {
  if (!val) {
    emit(`close`)
  }
}
const captchaEnabled = ref(true)
const codeUrl = ref(``)
const accountInfo = useStorage(`accountInfo`, { username: ``, password: ``, rememberMe: false })
const schema = toTypedSchema(yup.object({
  username: yup.string().required(`登录账号不能为空`),
  password: yup.string().required(`密码不能为空`),
  code: yup.string().required(`验证码不能为空`),
  uuid: yup.string().optional(),
  rememberMe: yup.boolean().optional(),
}))
const loginForm = ref<LoginForm>({
  username: accountInfo.value.username,
  password: accountInfo.value.password,
  rememberMe: accountInfo.value.rememberMe,
  code: ``,
  uuid: ``,
})
function handleSubmit(values: any) {
  console.log(`values`, values)
  console.log(`loginForm`, loginForm.value)
  values.uuid = loginForm.value.uuid
  login(values).then((res: any) => {
    console.log(`登录成功`, res)
    if (res.code === 200) {
      const isLogin = useStorage(`isLogin`, false)
      isLogin.value = true
      const token = useStorage(`token`, ``)
      token.value = `Bearer ${res.token}`
      console.log(`token`, token.value)
      if (values.rememberMe) {
        const accountInfo = useStorage(`accountInfo`, { username: ``, password: ``, rememberMe: false })
        accountInfo.value = { username: values.username, password: values.password, rememberMe: values.rememberMe }
        console.log(`accountInfo`, accountInfo.value)
      }
      onUpdate(false)
      emit(`loginSuccess`)
      toast.success(`登录成功`)
    }
    else {
      console.log(`登录失败`, res)
      toast.error(`登录失败: ${res.msg}`)
    }
  })
}
watch(() => props.visible, (val) => {
  if (val) {
    refreshCode()
  }
})
function refreshCode() {
  getCodeImg().then((res: any) => {
    if (res.code !== 200) {
      return toast.error(res.msg)
    }
    captchaEnabled.value = res.captchaEnabled === undefined ? true : res.captchaEnabled
    if (captchaEnabled.value) {
      codeUrl.value = `data:image/gif;base64,${res.img}`
      loginForm.value.uuid = res.uuid
    }
  })
}
function getCode() {
  refreshCode()
}
</script>

<template>
  <div>
    <Dialog :open="props.visible" @update:open="onUpdate">
      <DialogContent>
        <DialogHeader>
          <DialogTitle>登录</DialogTitle>
        </DialogHeader>
        <Form :validation-schema="schema" :initial-values="loginForm" @submit="handleSubmit">
          <Field v-slot="{ field, errorMessage }" name="username">
            <FormItem label="账号" required :error="errorMessage">
              <Input
                v-bind="field"
                v-model.trim="field.value"
                placeholder="请输入账号"
              />
            </FormItem>
          </Field>
          <Field v-slot="{ field, errorMessage }" name="password">
            <FormItem label="密码" required :error="errorMessage">
              <Input
                v-bind="field"
                v-model.trim="field.value"
                type="password"
                placeholder="请输入密码"
              />
            </FormItem>
          </Field>
          <Field v-slot="{ field, errorMessage }" name="code">
            <FormItem label="验证码" required :error="errorMessage">
              <Input
                v-bind="field"
                v-model.trim="field.value"
                placeholder="请输入验证码"
              />
              <img :src="codeUrl" class="login-code-img" @click="getCode">
            </FormItem>
          </Field>
          <Field v-slot="{ field, errorMessage }" name="rememberMe">
            <FormItem label="记住我" required :error="errorMessage">
              <Switch
                :checked="field.value"
                @update:checked="field.onChange"
              />
            </FormItem>
          </Field>
          <FormItem class="btns">
            <Button type="primary" class="mr-2">
              登录
            </Button>
            <Button type="primary" @click="onUpdate(false)">
              取消
            </Button>
          </FormItem>
        </Form>
      </DialogContent>
    </Dialog>
  </div>
</template>

<style scoped lang="less">
.login-code-img {
  width: 120px;
  height: 40px;
  margin-left: 10px;
}
.btns {
  display: flex;
  justify-content: center;
}
</style>
