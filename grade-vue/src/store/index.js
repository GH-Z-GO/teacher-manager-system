import { createPinia } from 'pinia'

const pinia = createPinia()

// 持久化
pinia.use(({ store }) => {
  const storedState = localStorage.getItem(`pinia-${store.$id}`)
  if (storedState) {
    store.$patch(JSON.parse(storedState))
  }
  store.$subscribe((mutation, state) => {
    localStorage.setItem(`pinia-${store.$id}`, JSON.stringify(state))
  })
})

export default pinia

// 用户状态
import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export const useStore = defineStore('user', {
  state: () => ({
    token: '',
    userId: '',
    username: '',
    role: '',
    name: ''
  }),
  actions: {
    setUser(data) {
      this.token = data.token
      this.userId = data.userId
      this.username = data.username
      this.role = data.role
      this.name = data.name
    },
    logout() {
      this.token = ''
      this.userId = ''
      this.username = ''
      this.role = ''
      this.name = ''
    }
  }
})
