import { Component } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ElementService } from '../../service/element';
import { Element } from '../../entity/element';

@Component({
  standalone: false,
  templateUrl: './element-add.component.html'
})
export class ElementAddComponent {

  element: Element = { id: '0', name: '', amount: 0 };
  categoryId: string;

  constructor(
    private route: ActivatedRoute,
    private service: ElementService,
    private router: Router
  ) {
    this.categoryId = String(this.route.snapshot.paramMap.get('cid'));
  }

  save(): void {
    this.service.create(this.categoryId, this.element).subscribe(() => {
      this.router.navigate(['/api/categories', this.categoryId]);
    });
  }
}
