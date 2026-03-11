import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { CategoryService } from '../../service/category';
import { Category } from '../../entity/category';

@Component({
  standalone: false,
  templateUrl: './category-edit.component.html'
})
export class CategoryEditComponent implements OnInit {

  category!: Category;

  constructor(
    private route: ActivatedRoute,
    private service: CategoryService,
    private router: Router
  ) {}

  ngOnInit(): void {
    const id = String(this.route.snapshot.paramMap.get('id'));
    this.service.findById(id).subscribe(c => this.category = c);
  }

  update(): void {
    this.service.update(this.category.id, this.category).subscribe(() => {
      this.router.navigateByUrl('/api/categories');
    });
  }
}
