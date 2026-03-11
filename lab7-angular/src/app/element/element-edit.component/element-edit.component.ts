import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ElementService } from '../../service/element';
import { Element } from '../../entity/element';

@Component({
  standalone: false,
  templateUrl: './element-edit.component.html'
})
export class ElementEditComponent implements OnInit {

  element!: Element;
  categoryId!: string;
  elementId!: string;

  constructor(
    private route: ActivatedRoute,
    private service: ElementService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.categoryId = String(this.route.snapshot.paramMap.get('cid'));
    this.elementId = String(this.route.snapshot.paramMap.get('eid'));

    this.service.findById(this.categoryId, this.elementId)
      .subscribe(e => this.element = e);
  }

  update(): void {
    this.service.update(this.categoryId, this.elementId, this.element)
      .subscribe(() => {
        this.router.navigate(['/api/categories', this.categoryId]);
      });
  }
}
