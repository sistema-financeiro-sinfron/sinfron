import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: '',
    loadComponent: () => import('./telas/inicio/inicio').then((tela) => tela.Inicio),
  },
  { path: '**', redirectTo: '' },
];
