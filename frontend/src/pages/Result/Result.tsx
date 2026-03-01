import { useEffect, useState } from 'react'
import { useSearchParams } from 'react-router-dom'
import { motion } from 'framer-motion'
import { SearchBar } from '@/components/SearchBar'
import { ResourceCard } from '@/components/BookCard'
import { LearningPath } from '@/components/LearningPath'
import { ExportButton } from '@/components/ExportButton'
import { useRecommendStore } from '@/stores'
import type { ResourceType, DifficultyLevel } from '@/types'
import { ResourceTypeLabels, DifficultyLabels } from '@/types'
import styles from './Result.module.css'

export default function Result() {
  const [searchParams, setSearchParams] = useSearchParams()
  const query = searchParams.get('q') || ''
  const {
    resources,
    learningPath,
    loading,
    total,
    fetchRecommend,
    setSearchKeyword,
  } = useRecommendStore()

  const [activeTab, setActiveTab] = useState<'all' | 'path'>('all')
  const [filterType, setFilterType] = useState<ResourceType | 'ALL'>('ALL')
  const [filterDifficulty, setFilterDifficulty] = useState<DifficultyLevel | 0>(0)

  useEffect(() => {
    if (query) {
      setSearchKeyword(query)
      fetchRecommend({ keyword: query })
    }
  }, [query])

  const handleSearch = (keyword: string) => {
    setSearchParams({ q: keyword })
  }

  // 过滤资源
  const filteredResources = resources.filter((r) => {
    if (filterType !== 'ALL' && r.type !== filterType) return false
    if (filterDifficulty !== 0 && r.difficulty !== filterDifficulty) return false
    return true
  })

  return (
    <div className={styles.page}>
      {/* 顶部搜索条 */}
      <div className={styles.topBar}>
        <div className="container">
          <div className={styles.topBarInner}>
            <SearchBar onSearch={handleSearch} placeholder={query || '搜索学习资源...'} />
          </div>
        </div>
      </div>

      <div className={`container ${styles.content}`}>
        {/* 结果头部 */}
        <div className={styles.resultHeader}>
          <div className={styles.resultInfo}>
            <h1 className={styles.resultTitle}>
              {query && <>「<span className={styles.keyword}>{query}</span>」的推荐结果</>}
            </h1>
            <p className={styles.resultCount}>
              {loading ? '搜索中...' : `共找到 ${total} 个相关资源`}
            </p>
          </div>
          {resources.length > 0 && (
            <ExportButton
              resourceIds={resources.map((r) => r.id)}
              learningPathId={learningPath?.id}
            />
          )}
        </div>

        {/* 标签切换 */}
        <div className={styles.tabs}>
          <button
            className={`${styles.tab} ${activeTab === 'all' ? styles.activeTab : ''}`}
            onClick={() => setActiveTab('all')}
          >
            <span>📚</span> 全部资源
          </button>
          {learningPath && (
            <button
              className={`${styles.tab} ${activeTab === 'path' ? styles.activeTab : ''}`}
              onClick={() => setActiveTab('path')}
            >
              <span>🗺️</span> 学习路线
            </button>
          )}
        </div>

        {/* 内容区 */}
        {activeTab === 'all' ? (
          <>
            {/* 筛选栏 */}
            <div className={styles.filters}>
              <div className={styles.filterGroup}>
                <span className={styles.filterLabel}>类型</span>
                <div className={styles.filterBtns}>
                  <button
                    className={`${styles.filterBtn} ${filterType === 'ALL' ? styles.activeFilter : ''}`}
                    onClick={() => setFilterType('ALL')}
                  >
                    全部
                  </button>
                  {(Object.entries(ResourceTypeLabels) as [ResourceType, string][]).map(
                    ([key, label]) => (
                      <button
                        key={key}
                        className={`${styles.filterBtn} ${filterType === key ? styles.activeFilter : ''}`}
                        onClick={() => setFilterType(key)}
                      >
                        {label}
                      </button>
                    )
                  )}
                </div>
              </div>

              <div className={styles.filterGroup}>
                <span className={styles.filterLabel}>难度</span>
                <div className={styles.filterBtns}>
                  <button
                    className={`${styles.filterBtn} ${filterDifficulty === 0 ? styles.activeFilter : ''}`}
                    onClick={() => setFilterDifficulty(0)}
                  >
                    全部
                  </button>
                  {(Object.entries(DifficultyLabels) as [string, string][]).map(
                    ([key, label]) => (
                      <button
                        key={key}
                        className={`${styles.filterBtn} ${filterDifficulty === Number(key) ? styles.activeFilter : ''}`}
                        onClick={() => setFilterDifficulty(Number(key) as DifficultyLevel)}
                      >
                        {label}
                      </button>
                    )
                  )}
                </div>
              </div>
            </div>

            {/* 资源网格 */}
            {loading ? (
              <div className={styles.loadingGrid}>
                {Array.from({ length: 6 }).map((_, i) => (
                  <div key={i} className={styles.skeleton}>
                    <div className={styles.skeletonCover} />
                    <div className={styles.skeletonContent}>
                      <div className={styles.skeletonLine} style={{ width: '80%' }} />
                      <div className={styles.skeletonLine} style={{ width: '60%' }} />
                      <div className={styles.skeletonLine} style={{ width: '90%' }} />
                    </div>
                  </div>
                ))}
              </div>
            ) : filteredResources.length > 0 ? (
              <motion.div
                className={styles.resourceGrid}
                initial={{ opacity: 0 }}
                animate={{ opacity: 1 }}
                transition={{ duration: 0.3 }}
              >
                {filteredResources.map((resource, index) => (
                  <ResourceCard key={resource.id} resource={resource} index={index} />
                ))}
              </motion.div>
            ) : (
              <div className={styles.empty}>
                <span className={styles.emptyIcon}>🔍</span>
                <h3>暂无匹配结果</h3>
                <p>试试换个关键词搜索吧</p>
              </div>
            )}
          </>
        ) : (
          // 学习路线
          learningPath && (
            <motion.div
              initial={{ opacity: 0, y: 16 }}
              animate={{ opacity: 1, y: 0 }}
              transition={{ duration: 0.4 }}
            >
              <LearningPath path={learningPath} resources={resources} />
            </motion.div>
          )
        )}
      </div>
    </div>
  )
}
