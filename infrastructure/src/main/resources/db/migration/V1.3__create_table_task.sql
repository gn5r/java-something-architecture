use task;

create table if not exists task (
    id int not null auto_increment primary key comment 'ID',
    title varchar(255) not null comment 'タイトル',
    content text comment '内容',
    start_date date comment '開始日',
    due_date date comment '期限日',
    priority varchar(16) comment '優先度',
    status varchar(32) comment 'ステータス',
    created_at timestamp default current_timestamp comment '作成日時',
    updated_at timestamp default current_timestamp on update current_timestamp comment '更新日時',
    deleted_at timestamp null comment '削除日時',
    deleted_flag boolean default false comment '削除フラグ'
) character set utf8mb4 collate utf8mb4_general_ci comment 'タスク管理テーブル';