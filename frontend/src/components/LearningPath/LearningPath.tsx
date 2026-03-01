import { motion } from 'framer-motion'
import type { LearningPath as LearningPathType, Resource } from '@/types'
import styles from './LearningPath.module.css'

interface LearningPathProps {
  path: LearningPathType
  resources: Resource[]
}

export default function LearningPath({ path, resources }: LearningPathProps) {
  const getResource = (id: number) => resources.find((r) => r.id === id)

  return (
    <div className={styles.container}>
      <div className={styles.header}>
        <div className={styles.headerIcon}>🗺️</div>
        <div className={styles.headerText}>
          <h2 className={styles.title}>{path.name}</h2>
          <p className={styles.desc}>{path.description}</p>
        </div>
      </div>

      <div className={styles.timeline}>
        {path.steps.map((step, index) => (
          <motion.div
            key={step.order}
            className={styles.step}
            initial={{ opacity: 0, x: -24 }}
            animate={{ opacity: 1, x: 0 }}
            transition={{ duration: 0.4, delay: index * 0.12 }}
          >
            {/* 时间线节点 */}
            <div className={styles.node}>
              <div className={styles.nodeCircle}>
                <span>{step.order}</span>
              </div>
              {index < path.steps.length - 1 && <div className={styles.nodeLine} />}
            </div>

            {/* 步骤内容 */}
            <div className={styles.stepContent}>
              <div className={styles.stepHeader}>
                <h3 className={styles.stepTitle}>{step.title}</h3>
                {step.description && (
                  <p className={styles.stepDesc}>{step.description}</p>
                )}
              </div>

              {/* 关联资源 */}
              {step.resourceIds.length > 0 && (
                <div className={styles.resources}>
                  {step.resourceIds.map((rid) => {
                    const res = getResource(rid)
                    if (!res) return null
                    return (
                      <div key={rid} className={styles.resourceChip}>
                        <span className={styles.resourceIcon}>
                          {res.type === 'BOOK' ? '📖' : res.type === 'WEBSITE' ? '🌐' : '📝'}
                        </span>
                        <span className={styles.resourceName}>{res.title}</span>
                        <span className={styles.resourceRating}>★ {res.rating.toFixed(1)}</span>
                      </div>
                    )
                  })}
                </div>
              )}
            </div>
          </motion.div>
        ))}
      </div>
    </div>
  )
}
