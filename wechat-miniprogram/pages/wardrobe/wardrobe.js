// pages/wardrobe/wardrobe.js
const app = getApp()
const request = require('../../utils/request')

Page({
  data: {
    items: [],
    filteredItems: [],
    currentFilter: 'ALL',
    loading: false,
    topCount: 0,
    bottomCount: 0
  },

  onLoad() {
    this.loadWardrobeItems()
  },

  onShow() {
    this.loadWardrobeItems()
  },

  onPullDownRefresh() {
    this.loadWardrobeItems().then(() => {
      wx.stopPullDownRefresh()
    })
  },

  async loadWardrobeItems() {
    const userId = app.getUserId()
    if (!userId) {
      wx.redirectTo({
        url: '/pages/login/login'
      })
      return
    }

    this.setData({ loading: true })

    try {
      const items = await request.get(`/wardrobe/items/${userId}`)
      this.updateItems(items)
    } catch (err) {
      console.error('获取衣柜失败:', err)
      // 使用 mock 数据
      const mockItems = [
        { id: 1, category: 'TOP', subCategory: 'T恤', color: '白色', brand: 'UNIQLO', season: '夏季' },
        { id: 2, category: 'BOTTOM', subCategory: '牛仔裤', color: '深蓝', brand: 'Levis', season: '四季' },
        { id: 3, category: 'SHOES', subCategory: '运动鞋', color: '白色', brand: 'Nike', season: '四季' }
      ]
      this.updateItems(mockItems)
    } finally {
      this.setData({ loading: false })
    }
  },

  updateItems(items) {
    // 计算统计
    const topCount = items.filter(i => i.category === 'TOP').length
    const bottomCount = items.filter(i => i.category === 'BOTTOM').length

    this.setData({
      items,
      topCount,
      bottomCount
    })

    this.applyFilter()
  },

  applyFilter() {
    const { items, currentFilter } = this.data
    let filteredItems = items

    if (currentFilter !== 'ALL') {
      filteredItems = items.filter(item => item.category === currentFilter)
    }

    this.setData({ filteredItems })
  },

  onFilterChange(e) {
    const filter = e.currentTarget.dataset.filter
    this.setData({ currentFilter: filter }, () => {
      this.applyFilter()
    })
  },

  goToAddClothes() {
    wx.navigateTo({
      url: '/pages/addClothes/addClothes'
    })
  },

  onDeleteItem(e) {
    const id = e.currentTarget.dataset.id
    wx.showModal({
      title: '确认删除',
      content: '确定要删除这件衣服吗？',
      success: (res) => {
        if (res.confirm) {
          // 实际应该调用删除接口
          const items = this.data.items.filter(item => item.id !== id)
          this.updateItems(items)
          wx.showToast({
            title: '已删除',
            icon: 'success'
          })
        }
      }
    })
  }
})
