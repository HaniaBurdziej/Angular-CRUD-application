import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { CategoryService } from '../../service/category';
import { Category } from '../../entity/category';

@Component({
  standalone: false,
  templateUrl: './category-add.component.html'
})
export class CategoryAddComponent {

  category: Category = { id: '0', name: '' };

  constructor(
    private service: CategoryService,
    private router: Router
  ) {}

  save(): void {
    this.service.create(this.category).subscribe(() => {
      this.router.navigateByUrl('/api/categories');
    });
  }
}
