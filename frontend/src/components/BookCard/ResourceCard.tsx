import { motion } from 'framer-motion'
import { useNavigate } from 'react-router-dom'
import type { Resource } from '@/types'
import { ResourceTypeLabels, DifficultyLabels } from '@/types'
import styles from './ResourceCard.module.css'

interface ResourceCardProps {
  resource: Resource
  index?: number
}

const typeColors: Record<string, string> = {
  BOOK: '#7c5cfc',
  WEBSITE: '#0ea5e9',
  BLOG: '#f59e0b',
}

const defaultCovers: Record<string, string> = {
  BOOK: '📖',
  WEBSITE: '🌐',
  BLOG: '📝',
}

export default function ResourceCard({ resource, index = 0 }: ResourceCardProps) {
  const navigate = useNavigate()

  const handleClick = () => {
    navigate(`/detail/${resource.type.toLowerCase()}/${resource.id}`)
  }

  return (
    <motion.div
      className={styles.card}
      initial={{ opacity: 0, y: 20 }}
      animate={{ opacity: 1, y: 0 }}
      transition={{ duration: 0.4, delay: index * 0.06 }}
      whileHover={{ y: -4 }}
      onClick={handleClick}
    >
      {/* 封面区域 */}
      <div className={styles.cover}>
        {resource.coverUrl ? (
          <img src={resource.coverUrl} alt={resource.title} className={styles.coverImg} />
        ) : (
          <div className={styles.coverPlaceholder}>
            <span className={styles.coverEmoji}>{defaultCovers[resource.type]}</span>
          </div>
        )}
        <div
          className={styles.typeBadge}
          style={{ background: typeColors[resource.type] }}
        >
          {ResourceTypeLabels[resource.type]}
        </div>
      </div>

      {/* 内容区域 */}
      <div className={styles.content}>
        <h3 className={styles.title}>{resource.title}</h3>

        {resource.author && (
          <p className={styles.author}>{resource.author}</p>
        )}

        <p className={styles.description}>{resource.description}</p>

        {/* 标签 */}
        <div className={styles.tags}>
          <span className={styles.difficultyTag}>
            {DifficultyLabels[resource.difficulty]}
          </span>
          {resource.tags.slice(0, 3).map((tag) => (
            <span key={tag} className={styles.tag}>
              {tag}
            </span>
          ))}
        </div>

        {/* 底部信息 */}
        <div className={styles.footer}>
          <div className={styles.rating}>
            <span className={styles.star}>★</span>
            <span>{resource.rating.toFixed(1)}</span>
          </div>
          <div className={styles.score}>
            推荐度 {resource.recommendScore}%
          </div>
        </div>
      </div>
    </motion.div>
  )
}
