// pages/profile/profile.js
const app = getApp()
const request = require('../../utils/request')

Page({
  data: {
    userId: null,
    profile: {},
    isEditing: false,
    loading: false,
    editData: {},

    bodyTypeMap: {
      'SLIM': '偏瘦',
      'STANDARD': '标准',
      'ATHLETIC': '健美',
      'CURVY': '丰满'
    },

    bodyTypeOptions: [
      { label: '偏瘦', value: 'SLIM' },
      { label: '标准', value: 'STANDARD' },
      { label: '健美', value: 'ATHLETIC' },
      { label: '丰满', value: 'CURVY' }
    ]
  },

  onLoad() {
    this.loadProfile()
  },

  onShow() {
    this.loadProfile()
  },

  async loadProfile() {
    const userId = app.getUserId()
    if (!userId) {
      wx.redirectTo({
        url: '/pages/login/login'
      })
      return
    }

    this.setData({ userId })

    try {
      const profile = await request.get(`/user/profile/${userId}`)
      this.setData({ profile })
    } catch (err) {
      console.error('获取用户画像失败:', err)
      // Mock 数据
      this.setData({
        profile: {
          userId,
          nickName: '测试用户',
          gender: 'MALE',
          height: 175,
          weight: 70,
          bodyType: 'STANDARD',
          city: '上海',
          stylePreference: 'CASUAL,BUSINESS',
          budgetMonthly: 2000
        }
      })
    }
  },

  toggleEdit() {
    const { isEditing, profile } = this.data
    
    if (!isEditing) {
      // 进入编辑模式
      this.setData({
        isEditing: true,
        editData: { ...profile }
      })
    } else {
      // 取消编辑
      this.setData({
        isEditing: false,
        editData: {}
      })
    }
  },

  onEditInput(e) {
    const { field } = e.currentTarget.dataset
    const { value } = e.detail
    
    this.setData({
      [`editData.${field}`]: value
    })
  },

  onEditChange(e) {
    const { field, value } = e.currentTarget.dataset
    
    this.setData({
      [`editData.${field}`]: value
    })
  },

  async onSave() {
    const { editData } = this.data
    
    this.setData({ loading: true })

    try {
      await request.post('/user/profile', {
        ...editData,
        height: parseInt(editData.height) || editData.height,
        weight: parseInt(editData.weight) || editData.weight,
        budgetMonthly: parseInt(editData.budgetMonthly) || editData.budgetMonthly
      })

      wx.showToast({
        title: '保存成功',
        icon: 'success'
      })

      this.setData({
        isEditing: false,
        profile: editData
      })

    } catch (err) {
      console.error('保存失败:', err)
      wx.showToast({
        title: '保存失败',
        icon: 'none'
      })
    } finally {
      this.setData({ loading: false })
    }
  },

  clearCache() {
    wx.showModal({
      title: '确认清除',
      content: '确定要清除本地缓存吗？',
      success: (res) => {
        if (res.confirm) {
          wx.clearStorage()
          wx.showToast({
            title: '已清除',
            icon: 'success'
          })
        }
      }
    })
  },

  aboutApp() {
    wx.showModal({
      title: '关于 AI穿搭助手',
      content: '版本：1.0.0\n基于 AI 的智能穿搭推荐小程序',
      showCancel: false
    })
  },

  onLogout() {
    wx.showModal({
      title: '确认退出',
      content: '确定要退出登录吗？',
      success: (res) => {
        if (res.confirm) {
          app.setUserId(null)
          wx.redirectTo({
            url: '/pages/login/login'
          })
        }
      }
    })
  }
})
