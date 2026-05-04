import { Routes } from '@angular/router';
import { HomeComponent } from './pages/home/home.component';
import { LoginComponent } from './pages/auth/login/login.component';
import { RegisterComponent } from './pages/auth/register/register.component';
import { PrivateHomeComponent } from './pages/private-home/private-home.component';
import { authGuard } from './core/auth/auth.guard';
import { ClientListComponent } from './pages/clients/client-list/client-list.component';
import { ClientFormComponent } from './pages/clients/client-form/client-form.component';
import { ClientDetailComponent } from './pages/clients/client-detail/client-detail.component';
import { CaseListComponent } from './pages/cases/case-list/case-list.component';
import { CaseFormComponent } from './pages/cases/case-form/case-form.component';
import { CaseDetailComponent } from './pages/cases/case-detail/case-detail.component';

export const routes: Routes = [
  {
    path: '',
    component: HomeComponent
  },
  {
    path: 'login',
    component: LoginComponent
  },
  {
    path: 'register',
    component: RegisterComponent
  },
  {
    path: 'app',
    component: PrivateHomeComponent,
    canActivate: [authGuard]
  },
  {
    path: 'app/clients',
    component: ClientListComponent,
    canActivate: [authGuard]
  },
  {
    path: 'app/clients/new',
    component: ClientFormComponent,
    canActivate: [authGuard]
  },
  {
    path: 'app/clients/:id',
    component: ClientDetailComponent,
    canActivate: [authGuard]
  },
  {
    path: 'app/clients/:id/edit',
    component: ClientFormComponent,
    canActivate: [authGuard]
  },
  {
    path: 'app/cases',
    component: CaseListComponent,
    canActivate: [authGuard]
  },
  {
    path: 'app/cases/new',
    component: CaseFormComponent,
    canActivate: [authGuard]
  },
  {
    path: 'app/cases/:id',
    component: CaseDetailComponent,
    canActivate: [authGuard]
  },
  {
    path: 'app/cases/:id/edit',
    component: CaseFormComponent,
    canActivate: [authGuard]
  },
  {
    path: '**',
    redirectTo: ''
  }
];
