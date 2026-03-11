import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CategoryService } from '../../service/category';
import { Category } from '../../entity/category';

@Component({
  selector: 'app-category-list',
  standalone: false,
  templateUrl: './category-list.component.html'
})
export class CategoryListComponent implements OnInit {

  categories: Category[] = [];

  constructor(private service: CategoryService, private cdr: ChangeDetectorRef) {}

  ngOnInit(): void {
    this.load();
    this.cdr.detectChanges();
  }

  load(): void {
    this.service.findAll().subscribe(data => this.categories = data);
    this.cdr.detectChanges();
  }

  delete(id: string): void {
    this.service.delete(id).subscribe(() => this.load());
    this.cdr.detectChanges();
  }
}
