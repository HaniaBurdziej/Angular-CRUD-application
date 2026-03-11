import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { CategoryListComponent } from './category/category-list.component/category-list.component';
import { CategoryAddComponent } from './category/category-add.component/category-add.component';
import { CategoryEditComponent } from './category/category-edit.component/category-edit.component';
import { CategoryDetailsComponent } from './category/category-details.component/category-details.component';

import { ElementAddComponent } from './element/element-add.component/element-add.component';
import { ElementEditComponent } from './element/element-edit.component/element-edit.component';
import { ElementDetailsComponent } from './element/element-details.component/element-details.component';

const routes: Routes = [
  { path: 'api/categories', component: CategoryListComponent },
  { path: 'api/categories/add', component: CategoryAddComponent },
  { path: 'api/categories/:id', component: CategoryDetailsComponent },
  { path: 'api/categories/:id/edit', component: CategoryEditComponent },


  { path: 'api/categories/:cid/elements/add', component: ElementAddComponent },
  { path: 'api/categories/:cid/elements/:eid', component: ElementDetailsComponent },
  { path: 'api/categories/:cid/elements/:eid/edit', component: ElementEditComponent }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule {}
