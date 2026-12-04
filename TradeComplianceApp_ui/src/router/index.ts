import { createRouter, createWebHashHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import ComplianceRules from '../components/ComplianceRules.vue';
import ComplianceRuleDetail from '../components/ComplianceRuleDetail.vue';
import ComplianceChecks from '../components/ComplianceChecks.vue';
import ComplianceCheckDetail from '../components/ComplianceCheckDetail.vue';
import ComplianceViolations from '../components/ComplianceViolations.vue';
import ComplianceViolationDetail from '../components/ComplianceViolationDetail.vue';
import RestrictedInstruments from '../components/RestrictedInstruments.vue';
import RestrictedInstrumentDetail from '../components/RestrictedInstrumentDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/complianceRules',
    name: 'ComplianceRules',
    component: ComplianceRules
  },
  {
    path: '/complianceRule/:id',
    name: 'ComplianceRuleDetail',
    component: ComplianceRuleDetail,
    props: true
  },
  {
    path: '/complianceChecks',
    name: 'ComplianceChecks',
    component: ComplianceChecks
  },
  {
    path: '/complianceCheck/:id',
    name: 'ComplianceCheckDetail',
    component: ComplianceCheckDetail,
    props: true
  },
  {
    path: '/complianceViolations',
    name: 'ComplianceViolations',
    component: ComplianceViolations
  },
  {
    path: '/complianceViolation/:id',
    name: 'ComplianceViolationDetail',
    component: ComplianceViolationDetail,
    props: true
  },
  {
    path: '/restrictedInstruments',
    name: 'RestrictedInstruments',
    component: RestrictedInstruments
  },
  {
    path: '/restrictedInstrument/:id',
    name: 'RestrictedInstrumentDetail',
    component: RestrictedInstrumentDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHashHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
