import { NgModule, provideBrowserGlobalErrorListeners } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing-module';
import { App } from './app';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { CategoryListComponent } from './category/category-list.component/category-list.component';
import { CategoryAddComponent } from './category/category-add.component/category-add.component';
import { CategoryEditComponent } from './category/category-edit.component/category-edit.component';
import { CategoryDetailsComponent } from './category/category-details.component/category-details.component';
import { ElementAddComponent } from './element/element-add.component/element-add.component';
import { ElementEditComponent } from './element/element-edit.component/element-edit.component';
import { ElementDetailsComponent } from './element/element-details.component/element-details.component';


@NgModule({
  declarations: [
    App,
    CategoryListComponent,
    CategoryAddComponent,
    CategoryEditComponent,
    CategoryDetailsComponent,
    ElementAddComponent,
    ElementEditComponent,
    ElementDetailsComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    FormsModule
  ],
  providers: [
    provideBrowserGlobalErrorListeners(),
  ],
  bootstrap: [App]
})
export class AppModule { }
