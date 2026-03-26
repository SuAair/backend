import Vue from 'vue'
import VueRouter from 'vue-router'
import Home from '@/views/Home.vue'
import Article from '@/views/Article.vue'
import Archive from '@/views/Archive.vue'
import About from '@/views/About.vue'
import Links from '@/views/Links.vue'
import Admin from '@/views/Admin.vue'
import Login from '@/views/Login.vue'

Vue.use(VueRouter)

const routes = [
  { path: '/', name: 'Home', component: Home },
  { path: '/article/:id', name: 'Article', component: Article },
  { path: '/archive', name: 'Archive', component: Archive },
  { path: '/about', name: 'About', component: About },
  { path: '/links', name: 'Links', component: Links },
  { path: '/login', name: 'Login', component: Login },
  { 
    path: '/admin', 
    name: 'Admin', 
    component: Admin,
    meta: { requiresAuth: true }
  },
  { path: '*', redirect: '/' }
]

const router = new VueRouter({
  mode: 'history',
  base: '/',
  routes,
  scrollBehavior() {
    return { x: 0, y: 0 }
  }
})

// 路由守卫：未登录跳转登录页
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('blog_token')
  if (to.meta.requiresAuth && !token) {
    next('/login')
  } else {
    next()
  }
})

export default router
