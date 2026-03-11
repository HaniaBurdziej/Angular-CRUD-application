import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import {ActivatedRoute} from '@angular/router';
import { ElementService } from '../../service/element';
import { Element } from '../../entity/element';

@Component({
  standalone: false,
  templateUrl: './element-details.component.html'
})
export class ElementDetailsComponent implements OnInit {

  element!: Element;
  categoryId!: string;

  constructor(
    private route: ActivatedRoute,
    private service: ElementService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.categoryId = String(this.route.snapshot.paramMap.get('cid'));
    const elementId = String(this.route.snapshot.paramMap.get('eid'));

    this.service.findById(this.categoryId, elementId)
      .subscribe(e => this.element = e);
  }
}
