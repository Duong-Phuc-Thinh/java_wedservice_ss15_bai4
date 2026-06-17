# Bai tap 4 - CustomUserDetailsService va PasswordEncoder

## Phan tich

`UserDetailsService` la thanh phan Spring Security dung de tai thong tin nguoi dung. Trong project nay, `CustomUserDetailsService` lay user tu database thong qua `UserRepository`, sau do map sang `UserDetails` gom username, password hash va authorities.

`PasswordEncoder` chiu trach nhiem hash password khi tao user va so khop password khi login. Spring Security khong giai ma hash; no dung `matches(rawPassword, encodedPassword)` de kiem tra password nguoi dung vua nhap.

Khong duoc luu password plain text hoac dung `NoOpPasswordEncoder` vi neu database, backup, log hoac tai khoan noi bo bi lo, attacker co ngay mat khau that. Nguoi dung thuong tai su dung password tren nhieu dich vu, nen mot database bi lo co the dan toi mat nhieu tai khoan khac.

`BCryptPasswordEncoder` duoc khuyen nghi vi BCrypt la ham bam mot chieu, co salt rieng cho moi password va co work factor de lam cham brute force.

## So do luong xac thuc

```mermaid
graph TD
    A[Client gui username/password] --> B[UsernamePasswordAuthenticationFilter]
    B --> C[AuthenticationManager]
    C --> D[DaoAuthenticationProvider]
    D --> E[CustomUserDetailsService.loadUserByUsername]
    E --> F[UserRepository]
    F --> G[(H2 Database: app_users, user_roles)]
    G --> F
    F --> E
    E --> H[UserDetails: username, passwordHash, authorities]
    H --> D
    D --> I[BCryptPasswordEncoder.matches]
    I -->|Dung password| J[Authentication thanh cong]
    I -->|Sai password| K[BadCredentialsException]
    J --> L[SecurityContext]
    L --> M[Cho phep truy cap endpoint duoc bao ve]
```

## Tai khoan test

Tat ca tai khoan co password la `password`.

| Username | Roles |
|---|---|
| `user` | `USER` |
| `librarian` | `USER`, `LIBRARIAN` |
| `admin` | `USER`, `LIBRARIAN`, `ADMIN` |

## Chay project

```bash
mvn spring-boot:run
```

Ung dung chay o:

```text
http://localhost:8084
```

## Test nhanh

- `GET /`: public.
- `GET /books`: can dang nhap.
- `GET /librarian/books`: can role `LIBRARIAN` hoac `ADMIN`.
- `GET /admin/users`: chi role `ADMIN`.
- H2 console: `http://localhost:8084/h2-console`
  - JDBC URL: `jdbc:h2:mem:edulibrary`
  - User Name: `sa`
  - Password: de trong

