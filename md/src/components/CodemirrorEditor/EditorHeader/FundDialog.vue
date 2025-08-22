<script setup lang="ts">
const props = defineProps({
  visible: {
    type: Boolean,
    default: false,
  },
})

const emit = defineEmits([`close`])

function onUpdate(val: boolean) {
  if (!val) {
    emit(`close`)
  }
}
</script>

<template>
  <Dialog :open="props.visible" @update:open="onUpdate">
    <DialogContent>
      <DialogHeader>
        <DialogTitle>赞赏</DialogTitle>
      </DialogHeader>
      <div class="text-center">
        <p>若觉得项目不错，可以通过以下方式支持我们～</p>
        <img
          src="../../../assets/images/wx-pay.png"
          class="mx-auto"
          style="width: 90%; border-radius: 10%;"
        >
      </div>

      <DialogFooter class="sm:justify-evenly">
        <Button @click="emit('close')">
          关闭
        </Button>
      </DialogFooter>
    </DialogContent>
  </Dialog>
</template>
