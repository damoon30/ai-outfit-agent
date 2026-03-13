// pages/index/index.js
const app = getApp()
const request = require('../../utils/request')

Page({
  data: {
    weather: {
      city: '上海',
      temperature: 18,
      desc: '多云',
      humidity: 65,
      wind: '东北风',
      icon: '⛅'
    },
    outfit: null,
    loading: false
  },

  onLoad() {
    this.loadTodayOutfit()
  },

  onShow() {
    // 每次显示页面时刷新
    if (!this.data.outfit) {
      this.loadTodayOutfit()
    }
  },

  onPullDownRefresh() {
    this.loadTodayOutfit().then(() => {
      wx.stopPullDownRefresh()
    })
  },

  async loadTodayOutfit() {
    const userId = app.getUserId()
    if (!userId) {
      wx.redirectTo({
        url: '/pages/login/login'
      })
      return
    }

    this.setData({ loading: true })

    try {
      const outfit = await request.get(`/outfit/today/${userId}`)
      this.setData({ 
        outfit,
        loading: false 
      })
    } catch (err) {
      console.error('获取穿搭失败:', err)
      this.setData({ loading: false })
      // 使用 mock 数据演示
      this.setMockData()
    }
  },

  setMockData() {
    // Mock 数据用于演示
    this.setData({
      outfit: {
        theme: '商务休闲风格',
        scene: 'COMMUTE',
        top: {
          type: 'WARDROBE',
          name: '白色基础T恤',
          category: 'TOP',
          color: '白色'
        },
        bottom: {
          type: 'WARDROBE',
          name: '修身牛仔裤',
          category: 'BOTTOM',
          color: '深蓝'
        },
        outer: {
          type: 'PRODUCT',
          name: '飞行员夹克',
          category: 'OUTER',
          color: '黑色'
        },
        shoes: {
          type: 'WARDROBE',
          name: '白色运动鞋',
          category: 'SHOES',
          color: '白色'
        },
        reasoning: '根据今天的天气（18°C 多云），推荐商务休闲风格。白色T恤搭配牛仔裤，清爽舒适；外搭飞行员夹克增加层次感；白色运动鞋既休闲又舒适。',
        shareCopy: '今日穿搭：商务休闲风✨ 简单舒适又得体，适合日常通勤～',
        recommendedProducts: [
          { productId: 6, name: '飞行员夹克', price: 499 },
          { productId: 10, name: '单肩包', price: 399 }
        ]
      }
    })
  },

  copyShareText() {
    const { shareCopy } = this.data.outfit
    wx.setClipboardData({
      data: shareCopy,
      success: () => {
        wx.showToast({
          title: '已复制',
          icon: 'success'
        })
      }
    })
  }
})
