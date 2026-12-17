ALTER TABLE reminder ADD COLUMN number_time integer;
ALTER TABLE reminder ADD COLUMN option_time varchar(20) check ((option_time in ('DAY','WEEK','MONTH')));