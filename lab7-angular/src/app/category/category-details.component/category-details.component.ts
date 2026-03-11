import { Component, OnInit } from '@angular/core';
import {ActivatedRoute} from '@angular/router';
import { CategoryService } from '../../service/category';
import { ElementService } from '../../service/element';
import { Category } from '../../entity/category';
import { Element } from '../../entity/element';

@Component({
  standalone: false,
  templateUrl: './category-details.component.html'
})
export class CategoryDetailsComponent implements OnInit {

  category!: Category;
  elements: Element[] = [];

  constructor(
    private route: ActivatedRoute,
    private categoryService: CategoryService,
    private elementService: ElementService
  ) {}

  ngOnInit(): void {
    const id = String(this.route.snapshot.paramMap.get('id'));

    this.categoryService.findById(id).subscribe(c => this.category = c);
    this.loadElements(id);
  }

  loadElements(categoryId: string): void {
    this.elementService.findAll(categoryId)
      .subscribe(e => this.elements = e);
  }

  deleteElement(elementId: string): void {
    this.elementService.delete(this.category.id, elementId)
      .subscribe(() => this.loadElements(this.category.id));
  }
}
