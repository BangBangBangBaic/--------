import { createBrowserRouter } from 'react-router-dom'
import { Layout } from '@/components/Layout'
import { Home } from '@/pages/Home'
import { Result } from '@/pages/Result'
import { Detail } from '@/pages/Detail'
import { SavedList } from '@/pages/SavedList'

const router = createBrowserRouter([
  {
    path: '/',
    element: <Layout />,
    children: [
      {
        index: true,
        element: <Home />,
      },
      {
        path: 'result',
        element: <Result />,
      },
      {
        path: 'detail/:type/:id',
        element: <Detail />,
      },
      {
        path: 'favorites',
        element: <SavedList />,
      },
    ],
  },
])

export default router
