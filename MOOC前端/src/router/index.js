import Vue from 'vue'
import VueRouter from 'vue-router'
import HomeView from '../views/HomeView.vue'
import AdminView from '../views/ManagementView/UserAdminView.vue'
import AboutView from '../views/ManagementView/PersonalCenter.vue'
import LoginView from "@/views/LoginView.vue";
import LayoutView from "@/views/ManagementView.vue";
import CoursesView from "@/views/ManagementView/CoursesAdminView.vue";
import CourseRegisterView from "@/views/CourseRegisterView.vue";
import CourseEditView from "@/views/CourseEdit/CourseEditView.vue";
import CourseBrowseView from "@/views/CourseBrowse/CourseDashboardView.vue";
import courseSectionsBrowseView from "@/views/CourseBrowse/CourseSectionsBrowseView.vue";
import CourseEditCatelogueView from "@/views/CourseEdit/CourseEditCatelogueView.vue";
import CourseEditIntroView from "@/views/CourseEdit/CourseEditIntroView.vue";
import CourseEditAnnouncementView from "@/views/CourseEdit/CourseEditAnnouncementView.vue";
import PersonalResourceCenterView from "@/views/ManagementView/PersonalResourceCenterView.vue";
import CourseSearchView from "@/views/CourseSearchView.vue";
import HomePageView from "@/views/HomePageView.vue";
import CourseEditDetailsView from "@/views/CourseEdit/CourseEditDetailsView.vue";
import UserAdminView from "@/views/ManagementView/UserAdminView.vue";
import CategoryManagementView from "@/views/ManagementView/CategoryManagementView.vue";
import CourseWelcome from "@/views/CourseEdit/CourseWelcome.vue";
import CourseDashboardView from "@/views/CourseBrowse/CourseDashboardView.vue";
import AdminDashboard from "@/views/ManagementView/AdminDashboard.vue";
import CourseCommentView from "@/views/CourseBrowse/CourseCommentView.vue";

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    name: 'LoginView',
    redirect:'/login',
  },
  {
    path: '/homepage',
    name: 'homepage',
    component: HomePageView,
  },

  {
    path: '/coursesReg',
    name:'courseReg',
    component: CourseRegisterView
  },
  {
    path:'/search',
    name:'courseSearch',
    component: CourseSearchView
  },
  {
    path: '/courses/:courseId/',
    name:'courseEdit',
    component: CourseEditView,
    props: true,
    children: [
      {
        path:'',
        name:'courseEditWelcome',
        component: CourseWelcome,
        props: true
      },
      {
        path:'catalogue',
        name:'courseEditCatalogue',
        component: CourseEditCatelogueView,
        props: true
      },
      {
        path:'main_page',
        name:'CourseEditIntroView',
        component: CourseEditIntroView,
        props: true
      },
      // {
      //   path:'comment',
      //   name:'CourseCommentView',
      //   component: CourseCommentView,
      //   props: true
      // },

      {
        path:'/courses/:courseId/announcement',
        name:'CourseEditAnnouncementView',
        component: CourseEditAnnouncementView,
        props: true
      },
      {
        path:'dashboard',
        name:'CourseDashboardView',
        component: CourseDashboardView,
        props: true
      }
    ]
  },

  {
    path:'/courseBrowse',
    name:'courseBrowse',
    component: CourseBrowseView
  },

  {
    path:'/courses/:courseId/details/edit/:coursewareId',
    name:'CourseEditDetailsView',
    component: CourseEditDetailsView,
    props: true
  },
  {
    path:'/courseSectionBrowse/:courseId/details/view/:coursewareId',
    //这种写法通过类似this.$route.params.courseId // -> 123来访问具体的参数
    name:'CourseSectionBrowse',
    component: courseSectionsBrowseView,
    children:[
      //未来可以加入quiz之类的
    ]
  },

  {
    path: '/home',
    name: 'layoutView',
    component: LayoutView,
    children :[

      {
        path: '/courses',
        name: 'courses',
        component: CoursesView
      },
      {
        path: '/admin',
        name: 'UserAdminView',
        component: UserAdminView
      },
      {
        path: '/admin/dashboard',
        name: 'AdminDashboardView',
        component: AdminDashboard
      },
      {
        path: '/personal_setting',
        name: 'about',
        component: AboutView
      },
      {
        path:'/personalResources',
        name:'personalResources',
        component: PersonalResourceCenterView
      },
      {
        path:"/courseCategory",
        name:'CategoryManagementView',
        component: CategoryManagementView
      }
    ]
  },
  {
    path: '/login',
    name: 'login',
    component: LoginView



    // route level code-splitting
    // this generates a separate chunk (about.[hash].js) for this route
    // which is lazy-loaded when the route is visited.
    //component: () => import(/* webpackChunkName: "about" */ '../views/PersonalCenter.vue')
  },
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

router.beforeEach((to, from, next) => {
  if (to.path === '/login') {
    next();
  }
  const user = localStorage.getItem('user');
  if (!user && to.path !== '/login') {
    next('/login');
  }
  next();
});

export default router
