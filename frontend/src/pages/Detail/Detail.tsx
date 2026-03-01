import { useEffect, useState } from 'react'
import { useParams, useNavigate } from 'react-router-dom'
import { motion } from 'framer-motion'
import { resourceApi } from '@/services/api'
import { useFavoriteStore } from '@/stores'
import type { Resource } from '@/types'
import { ResourceTypeLabels, DifficultyLabels } from '@/types'
import styles from './Detail.module.css'

const typeEmoji: Record<string, string> = {
  book: '📖',
  website: '🌐',
  blog: '📝',
}

export default function Detail() {
  const { type, id } = useParams<{ type: string; id: string }>()
  const navigate = useNavigate()
  const [resource, setResource] = useState<Resource | null>(null)
  const [loading, setLoading] = useState(true)
  const { isFavorited, addFavorite, removeFavorite } = useFavoriteStore()

  useEffect(() => {
    if (type && id) {
      setLoading(true)
      resourceApi
        .getDetail(type, Number(id))
        .then((res) => {
          setResource(res.data.data)
        })
        .catch(console.error)
        .finally(() => setLoading(false))
    }
  }, [type, id])

  if (loading) {
    return (
      <div className={styles.page}>
        <div className="container">
          <div className={styles.loadingState}>
            <div className={styles.spinner} />
            <p>加载中...</p>
          </div>
        </div>
      </div>
    )
  }

  if (!resource) {
    return (
      <div className={styles.page}>
        <div className="container">
          <div className={styles.errorState}>
            <span>😢</span>
            <h2>资源未找到</h2>
            <button className={styles.backBtn} onClick={() => navigate(-1)}>
              返回上一页
            </button>
          </div>
        </div>
      </div>
    )
  }

  const favorited = isFavorited(resource.type, resource.id)

  const handleToggleFavorite = () => {
    if (favorited) {
      removeFavorite(resource.id, resource.type, resource.id)
    } else {
      addFavorite(resource)
    }
  }

  return (
    <div className={styles.page}>
      {/* 顶部 Banner */}
      <div className={styles.banner}>
        <div className={styles.bannerOverlay} />
        <div className={`container ${styles.bannerContent}`}>
          <motion.button
            className={styles.backLink}
            onClick={() => navigate(-1)}
            initial={{ opacity: 0, x: -16 }}
            animate={{ opacity: 1, x: 0 }}
          >
            ← 返回
          </motion.button>
        </div>
      </div>

      <div className={`container ${styles.content}`}>
        <motion.div
          className={styles.card}
          initial={{ opacity: 0, y: 24 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.5 }}
        >
          <div className={styles.cardLayout}>
            {/* 左侧封面 */}
            <div className={styles.coverSection}>
              <div className={styles.cover}>
                {resource.coverUrl ? (
                  <img src={resource.coverUrl} alt={resource.title} />
                ) : (
                  <div className={styles.coverPlaceholder}>
                    <span>{typeEmoji[type || 'book']}</span>
                  </div>
                )}
              </div>
            </div>

            {/* 右侧信息 */}
            <div className={styles.infoSection}>
              <div className={styles.typeBadge}>
                {typeEmoji[type || 'book']} {ResourceTypeLabels[resource.type]}
              </div>

              <h1 className={styles.title}>{resource.title}</h1>

              {resource.author && (
                <p className={styles.author}>作者: {resource.author}</p>
              )}

              {resource.platform && (
                <p className={styles.platform}>平台: {resource.platform}</p>
              )}

              <div className={styles.meta}>
                <div className={styles.metaItem}>
                  <span className={styles.metaLabel}>评分</span>
                  <span className={styles.metaValue}>
                    <span className={styles.star}>★</span> {resource.rating.toFixed(1)}
                  </span>
                </div>
                <div className={styles.metaItem}>
                  <span className={styles.metaLabel}>难度</span>
                  <span className={styles.metaValue}>
                    {DifficultyLabels[resource.difficulty]}
                  </span>
                </div>
                <div className={styles.metaItem}>
                  <span className={styles.metaLabel}>推荐度</span>
                  <span className={styles.metaValue}>{resource.recommendScore}%</span>
                </div>
                <div className={styles.metaItem}>
                  <span className={styles.metaLabel}>分类</span>
                  <span className={styles.metaValue}>{resource.category}</span>
                </div>
              </div>

              <div className={styles.tags}>
                {resource.tags.map((tag) => (
                  <span key={tag} className={styles.tag}>
                    {tag}
                  </span>
                ))}
              </div>

              <div className={styles.actions}>
                <button
                  className={`${styles.favoriteBtn} ${favorited ? styles.favorited : ''}`}
                  onClick={handleToggleFavorite}
                >
                  {favorited ? '❤️ 已收藏' : '🤍 收藏'}
                </button>
                {resource.url && (
                  <a
                    href={resource.url}
                    target="_blank"
                    rel="noopener noreferrer"
                    className={styles.visitBtn}
                  >
                    访问资源 →
                  </a>
                )}
              </div>
            </div>
          </div>

          {/* 描述 */}
          <div className={styles.descSection}>
            <h2 className={styles.descTitle}>简介</h2>
            <p className={styles.descText}>{resource.description}</p>
          </div>
        </motion.div>
      </div>
    </div>
  )
}
