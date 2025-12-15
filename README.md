数据库使用Mysql
create table dish_info
(
    dish_id    char(8)        not null
        primary key,
    dish_name  varchar(20)    not null,
    price      decimal(10, 2) null,
    dish_image varchar(255)   null,
    category   tinyint        null comment '0表示热菜、1表示凉菜、2表示饮品、3表示甜点',
    status     tinyint        not null comment '菜品状态。1：启动 ，0：禁用'
);

create index dish_info_status_index
    on dish_info (status);

create table dish_season_cost
(
    dish_id     char(8)        not null,
    season      tinyint        not null comment '1-春, 2-夏, 3-秋, 4-冬',
    season_cost decimal(10, 2) not null,
    primary key (dish_id, season),
    constraint dish_season_cost_ibfk_1
        foreign key (dish_id) references dish_info (dish_id)
);

create table orders
(
    order_id      char(20)       not null
        primary key,
    table_number  int            not null,
    order_time    datetime       null,
    total_amount  decimal(10, 2) null,
    status        tinyint        not null comment '订单状态。1表示进行中，2表示已完成，3表示已取消.',
    serial_number int            not null comment '流水号(每天从1递增)'
);

create table order_detail
(
    order_id  char(20)       not null,
    dish_id   char(8)        not null,
    quantity  int            not null,
    price     decimal(10, 2) not null,
    cost      decimal(10, 2) not null,
    dish_name varchar(20)    not null,
    primary key (order_id, dish_id),
    constraint order_detail_ibfk_1
        foreign key (order_id) references orders (order_id)
);

create index dish_id
    on order_detail (dish_id);

create index orders_order_time_index
    on orders (order_time desc);

create table report
(
    report_id      char(15)    not null
        primary key,
    report_type    varchar(20) not null,
    generated_time datetime    not null,
    start_time     date        not null,
    end_time       date        not null
);

create table daily_profit_detail
(
    report_id varchar(15)    not null,
    date      date           not null,
    profit    decimal(10, 2) not null,
    primary key (report_id, date),
    constraint daily_profit_detail_report_report_id_fk
        foreign key (report_id) references report (report_id)
);

create table dish_frequency_detail
(
    report_id  char(15)    not null,
    dish_id    char(8)     not null,
    dish_count int         not null,
    dish_name  varchar(20) not null comment '菜品名称',
    primary key (report_id, dish_id),
    constraint dish_frequency_detail_ibfk_1
        foreign key (report_id) references report (report_id)
);

create index dish_id
    on dish_frequency_detail (dish_id);

create index report_generated_time_index
    on report (generated_time desc);

create table user_info
(
    user_id  varchar(8)   not null
        primary key,
    username varchar(20)  null,
    password varchar(20)  null,
    email    varchar(40)  null,
    avatar   varchar(255) null,
    role     tinyint      null
);

