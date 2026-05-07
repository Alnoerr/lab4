# Spring Lab 5 API OpenCollection

Set these variables before running requests:

- `baseUrl`: `http://localhost:8080`
- `userEmail`: `lab-user@example.com`
- `adminEmail`: `lab-admin@example.com`
- `createdUserEmail`: `lab-created-user@example.com`
- `password`: `qwerty123`
- `userToken`: paste response from `auth/04-login-user.yml`
- `adminToken`: paste response from `auth/05-login-admin.yml`
- `userId`: id returned by `users/01-create-user.yml` or `users/02-get-all-users.yml`
- `notificationId`: id returned by `notifications/01-create-notification.yml`

Recommended order:

1. Register user and admin.
2. Login as user and admin, then paste JWT values into `userToken` and `adminToken`.
3. Run admin/user access checks.
4. Create a user, copy its `id` to `userId`.
5. Create a notification, copy its `id` to `notificationId`.
6. Run read/update/filter requests.
7. Run delete requests last: delete the notification first, then delete the user.
