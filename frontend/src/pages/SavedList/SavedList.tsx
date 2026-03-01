import { useEffect } from 'react'
import { useNavigate } from 'react-router-dom'
import { motion } from 'framer-motion'
import { useFavoriteStore } from '@/stores'
import { ResourceTypeLabels } from '@/types'
import styles from './SavedList.module.css'

const typeEmoji: Record<string, string> = {
  BOOK: '📖',
  WEBSITE: '🌐',
  BLOG: '📝',
}

export default function SavedList() {
  const navigate = useNavigate()
  const { favorites, loading, total, fetchFavorites, removeFavorite } =
    useFavoriteStore()

  useEffect(() => {
    fetchFavorites()
  }, [])

  return (
    <div className={styles.page}>
      <div className={styles.header}>
        <div className="container">
          <motion.div
            initial={{ opacity: 0, y: 16 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.5 }}
          >
            <h1 className={styles.title}>❤️ 我的收藏</h1>
            <p className={styles.subtitle}>
              {loading ? '加载中...' : `共 ${total} 个收藏`}
            </p>
          </motion.div>
        </div>
      </div>

      <div className={`container ${styles.content}`}>
        {favorites.length === 0 && !loading ? (
          <div className={styles.empty}>
            <span className={styles.emptyIcon}>💝</span>
            <h3>暂无收藏</h3>
            <p>去搜索你感兴趣的学习资源，点击收藏吧</p>
            <button
              className={styles.exploreBtn}
              onClick={() => navigate('/')}
            >
              去探索
            </button>
          </div>
        ) : (
          <div className={styles.list}>
            {favorites.map((fav, index) => (
              <motion.div
                key={fav.id}
                className={styles.item}
                initial={{ opacity: 0, y: 12 }}
                animate={{ opacity: 1, y: 0 }}
                transition={{ duration: 0.3, delay: index * 0.05 }}
              >
                <div
                  className={styles.itemContent}
                  onClick={() =>
                    navigate(
                      `/detail/${fav.resourceType.toLowerCase()}/${fav.resourceId}`
                    )
                  }
                >
                  <div className={styles.itemIcon}>
                    {typeEmoji[fav.resourceType]}
                  </div>
                  <div className={styles.itemInfo}>
                    <h3 className={styles.itemTitle}>
                      {fav.resource?.title || `资源 #${fav.resourceId}`}
                    </h3>
                    <div className={styles.itemMeta}>
                      <span className={styles.itemType}>
                        {ResourceTypeLabels[fav.resourceType]}
                      </span>
                      <span className={styles.itemDate}>
                        收藏于 {new Date(fav.createdAt).toLocaleDateString('zh-CN')}
                      </span>
                    </div>
                  </div>
                </div>
                <button
                  className={styles.removeBtn}
                  onClick={() =>
                    removeFavorite(fav.id, fav.resourceType, fav.resourceId)
                  }
                >
                  取消收藏
                </button>
              </motion.div>
            ))}
          </div>
        )}
      </div>
    </div>
  )
}
