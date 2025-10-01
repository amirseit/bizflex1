create extension if not exists "uuid-ossp";

create table tenant (
  id uuid primary key,
  name text not null
);

insert into tenant(id, name) values
  ('11111111-1111-1111-1111-111111111111', 'Demo Tenant');

create table app_user (
  id uuid primary key default uuid_generate_v4(),
  tenant_id uuid not null references tenant(id),
  username text not null,
  created_at timestamptz not null default now()
);

create table product (
  id uuid primary key default uuid_generate_v4(),
  tenant_id uuid not null references tenant(id),
  name text not null,
  sku text not null unique,
  price_cents int not null default 0,
  created_at timestamptz not null default now()
);

create index on product(tenant_id);
