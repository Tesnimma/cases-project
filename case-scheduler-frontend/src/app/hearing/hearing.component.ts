import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-hearing',
  templateUrl: './hearing.component.html',
  styleUrls: ['./hearing.component.scss']
})
export class HearingComponent implements OnInit {
hearings = [
  {
    date: '2025-07-20',
    session: 'صباحاً',
    courtroom: 'قاعة 1',
    cases: [
      { title: 'قضية 1', description: 'تفاصيل القضية الأولى' },
      { title: 'قضية 2', description: 'تفاصيل القضية الثانية' },
    ]
  },
  {
    date: '2025-07-20',
    session: 'مساءً',
    courtroom: 'قاعة 2',
    cases: [
      { title: 'قضية 3', description: 'تفاصيل القضية الثالثة' },
    ]
  }
];

  constructor() { }

  ngOnInit(): void {
  }

}
