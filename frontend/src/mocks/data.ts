import type { Resource, LearningPath } from '@/types'

export const mockResources: Resource[] = [
  {
    id: 101,
    type: 'BOOK',
    title: 'JavaScript 高级程序设计（第4版）',
    author: 'Matt Frisbie',
    coverUrl: '',
    description:
      '全面覆盖 ECMAScript 最新特性，深入浅出地讲解 JavaScript 核心概念。从变量、作用域、闭包到异步编程、模块化，是前端开发者必读经典。',
    category: '前端开发',
    difficulty: 2,
    rating: 4.8,
    recommendScore: 96,
    tags: ['JavaScript', '前端', '经典'],
  },
  {
    id: 102,
    type: 'BOOK',
    title: 'React 设计原理',
    author: '卡颂',
    coverUrl: '',
    description:
      '深入 React 内部机制，从源码角度剖析 Fiber 架构、Hooks 实现原理、并发模式等核心概念。适合希望深入理解 React 的开发者。',
    category: '前端开发',
    difficulty: 3,
    rating: 4.6,
    recommendScore: 91,
    tags: ['React', '源码', '高级'],
  },
  {
    id: 103,
    type: 'WEBSITE',
    title: 'MDN Web Docs',
    url: 'https://developer.mozilla.org',
    description:
      'Mozilla 维护的 Web 技术权威文档，覆盖 HTML、CSS、JavaScript 的完整 API 参考和教程。是每位前端开发者都应该收藏的资源。',
    category: '前端开发',
    difficulty: 1,
    rating: 4.9,
    recommendScore: 98,
    tags: ['文档', 'Web', '权威'],
  },
  {
    id: 104,
    type: 'WEBSITE',
    title: 'React 官方文档',
    url: 'https://react.dev',
    description:
      'React 全新官方文档，以 Hooks 为核心重写，包含交互式教程和丰富的示例代码。学习 React 的最佳起点。',
    category: '前端开发',
    difficulty: 1,
    rating: 4.7,
    recommendScore: 95,
    tags: ['React', '官方', '入门'],
  },
  {
    id: 105,
    type: 'BLOG',
    title: 'Dan Abramov 的博客 — overreacted.io',
    author: 'Dan Abramov',
    url: 'https://overreacted.io',
    platform: '个人博客',
    description:
      'React 核心团队成员的技术博客，用通俗易懂的方式讲解 React 内部原理、JavaScript 概念和编程思维。',
    category: '前端开发',
    difficulty: 2,
    rating: 4.8,
    recommendScore: 93,
    tags: ['React', '深度', '思考'],
  },
  {
    id: 201,
    type: 'BOOK',
    title: 'Java 核心技术 卷I',
    author: 'Cay S. Horstmann',
    coverUrl: '',
    description:
      'Java 领域最经典的入门书籍之一，全面覆盖 Java SE 基础知识，包括面向对象、泛型、集合框架、并发编程等核心内容。',
    category: '后端开发',
    difficulty: 1,
    rating: 4.7,
    recommendScore: 94,
    tags: ['Java', '基础', '经典'],
  },
  {
    id: 202,
    type: 'BOOK',
    title: '深入理解 Java 虚拟机（第3版）',
    author: '周志明',
    coverUrl: '',
    description:
      '深入剖析 JVM 内存管理、垃圾回收、类加载机制、字节码执行引擎等核心原理。Java 高级开发者必读。',
    category: '后端开发',
    difficulty: 3,
    rating: 4.8,
    recommendScore: 92,
    tags: ['JVM', 'Java', '进阶'],
  },
  {
    id: 301,
    type: 'BLOG',
    title: '阮一峰的网络日志',
    author: '阮一峰',
    url: 'https://www.ruanyifeng.com/blog/',
    platform: '个人博客',
    description:
      '知名技术博主，每周更新科技爱好者周刊，涵盖前沿技术动态、开发工具推荐和深度技术教程。内容通俗易懂，适合各级开发者。',
    category: '综合',
    difficulty: 1,
    rating: 4.6,
    recommendScore: 90,
    tags: ['前端', '周刊', '入门'],
  },
]

export const mockLearningPath: LearningPath = {
  id: 1,
  name: 'React 前端开发学习路线',
  description:
    '从零基础到能独立开发 React 应用的完整学习路线，循序渐进掌握前端核心技能。',
  category: '前端开发',
  steps: [
    {
      order: 1,
      title: 'JavaScript 基础巩固',
      description: '掌握 ES6+ 核心语法、异步编程和模块化',
      resourceIds: [101, 103],
    },
    {
      order: 2,
      title: 'React 入门与实践',
      description: '学习 React 核心概念，掌握组件化开发和 Hooks',
      resourceIds: [104, 105],
    },
    {
      order: 3,
      title: 'React 深入与进阶',
      description: '理解 React 内部原理，掌握性能优化技巧',
      resourceIds: [102],
    },
  ],
}
