create user if not exists 'task'@'%' identified by 'task';
grant all on task.* to 'task'@'%' with grant option;