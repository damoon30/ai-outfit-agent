// pages/login/login.js
const app = getApp()
const request = require('../../utils/request')

Page({
  data: {
    nickName: '',
    gender: 'MALE',
    height: '',
    weight: '',
    city: '上海',
    loading: false
  },

  onLoad() {
    // 检查是否已登录
    const userId = app.getUserId()
    if (userId) {
      wx.switchTab({
        url: '/pages/index/index'
      })
    }
  },

  onNickNameInput(e) {
    this.setData({ nickName: e.detail.value })
  },

  onGenderSelect(e) {
    this.setData({ gender: e.currentTarget.dataset.gender })
  },

  onHeightInput(e) {
    this.setData({ height: e.detail.value })
  },

  onWeightInput(e) {
    this.setData({ weight: e.detail.value })
  },

  onCityInput(e) {
    this.setData({ city: e.detail.value })
  },

  async onLogin() {
    const { nickName, gender, height, weight, city } = this.data

    // 简单校验
    if (!nickName) {
      wx.showToast({ title: '请输入昵称', icon: 'none' })
      return
    }
    if (!height) {
      wx.showToast({ title: '请输入身高', icon: 'none' })
      return
    }
    if (!weight) {
      wx.showToast({ title: '请输入体重', icon: 'none' })
      return
    }

    this.setData({ loading: true })

    try {
      // 创建用户画像
      const profile = await request.post('/user/profile', {
        userId: 1, // 简化处理，实际应该后端生成
        nickName,
        gender,
        age: 25,
        height: parseInt(height),
        weight: parseInt(weight),
        bodyType: 'STANDARD',
        city,
        stylePreference: 'CASUAL',
        budgetMonthly: 2000
      })

      // 保存用户ID
      app.setUserId(profile.userId || 1)

      wx.showToast({
        title: '登录成功',
        icon: 'success'
      })

      // 跳转到首页
      setTimeout(() => {
        wx.switchTab({
          url: '/pages/index/index'
        })
      }, 1000)

    } catch (err) {
      console.error('登录失败:', err)
      wx.showToast({
        title: '登录失败，请重试',
        icon: 'none'
      })
    } finally {
      this.setData({ loading: false })
    }
  }
})
