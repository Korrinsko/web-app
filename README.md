Spring Boot の学習および実務レベルの理解を目的として作成しました。

# 🧪 ポーション在庫管理システム (Potion Inventory System)

Spring Boot を用いて開発した、シンプルな CRUD Web アプリケーションです。  
ポーション（魔法薬）の在庫を管理することを目的としています。

---

## 🚀 機能一覧

- ポーション一覧表示
- ポーション新規登録
- ポーション編集
- ポーション削除

---

## 🛠 使用技術

- Java 17
- Spring Boot
- Thymeleaf
- MyBatis（アノテーションベース）
- PostgreSQL

---

## 📂 プロジェクト構成
Controller → Service → Mapper → Database

レイヤードアーキテクチャを採用し、責務ごとにクラスを分離しています。

---

## 💡 特徴

- MyBatis による SQL のアノテーション管理
- Thymeleaf を用いたサーバーサイドレンダリング
- シンプルな構成で理解しやすい CRUD アプリケーション

---

## 📷 スクリーンショット

<img width="2560" height="1380" alt="47d0c75ba9f683dc955cc7cca8cd130a" src="https://github.com/user-attachments/assets/bf8c3e6e-d382-4af7-94b9-22ebb1746546" />


---

## ▶️ 起動方法

### 1. PostgreSQL データベース作成

```sql
create table potions (
    id serial primary key,
    name varchar(100),
    effect varchar(255),
    rarity varchar(50),
    price int
);
```
### 2. 設定ファイル修正
```java
spring.datasource.url=jdbc:postgresql://localhost:5432/potiondb
spring.datasource.username=postgres
spring.datasource.password=xxxx
```

### 3. アプリケーション起動
mvn spring-boot:run

### 4. アクセス
http://localhost:8080/potions
