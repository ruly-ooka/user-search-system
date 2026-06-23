# ユーザー検索アプリケーション 仕様書

Spring Boot、MyBatis、Lombok、およびThymeleafを使用した、基本的なWebアプリケーションのデータ取得フローを実装したサンプルプロジェクトの仕様書です。

---

## 1. システム概要
本アプリケーションは、ブラウザから指定されたユーザーID（`id`）を基にデータベースを検索し、該当するユーザー情報を画面に表示するWebアプリケーションです。
Web開発の基本である「3層アーキテクチャ（Controller - Service - Mapper）」に、画面表示（View）を加えた4つのレイヤーのデータ連携（バトンリレー）を学習するための最小構成となっています。

---

## 2. 利用技術・フレームワーク（技術スタック）

| 技術・ライブラリ | バージョン/用途 | 役割概要 |
| :--- | :--- | :--- |
| **Java** | 17以上推奨 | 開発言語 |
| **Spring Boot** | 3.x系 | アプリケーションの基盤フレームワーク。DIコンテナおよびWeb（MVC）機能を提供 |
| **MyBatis** | Spring Boot Starter | データマッパー（ORマッパー）。JavaのインターフェースとSQLを仲介 |
| **Lombok** | 開発支援ライブラリ | コンパイル時にGetter/Setter、コンストラクタ等の定型コードを自動生成 |
| **Thymeleaf** | テンプレートエンジン | HTML内にJavaのデータを埋め込んで動的に画面を生成するView技術 |

---

## 3. 画面・機能仕様

### 3.1 ユーザー詳細表示機能
* **URL**: `http://localhost:8080/search`
* **HTTPメソッド**: `GET`
* **リクエストパラメータ**:

| パラメータ名 | 型 | 必須 | 概要 |
| :--- | :--- | :--- | :--- |
| `id` | Long | ◯ | 検索対象となるユーザーのID（例: `?id=1`） |

### 3.2 画面表示仕様
1. **データが存在する場合**
   * データベースから取得した「ユーザーID」「お名前」「メールアドレス」を画面に表示する。
2. **データが存在しない場合（`null` の場合）**
   * 「指定されたIDのユーザーは見つかりませんでした。」というエラーメッセージを赤字で表示する。

---

## 4. アーキテクチャ・データフロー

データは以下の順に処理され、ブラウザへと返却されます。

1. **View (Thymeleaf: `user-detail.html`)**
   * ユーザーがブラウザからURL（例: `/search?id=1`）にアクセス。
2. **Controller (`UserController`)**
   * リクエスト（`id`）を受け取り、`UserService` に処理を委譲。
   * 返ってきたデータを `Model` オブジェクトに格納し、View名（`user-detail`）を返す。
3. **Service (`UserService`)**
   * ビジネスロジック層。Controllerから受け取った `id` をそのまま `UserMapper` に渡す。（将来的なバリデーションや業務ルールの拡張ポイント）
4. **Mapper (`UserMapper`)**
   * `@Select` アノテーションに定義されたSQL文を実行し、DBからレコードを取得。
   * 取得したデータを自動的に `User`（Model）オブジェクトにマッピングしてServiceへ返却。

---

## 5. クラス・ファイル構成

```text
src/main/java/com/example/demo/
│
├── controller/
│   └── UserController.java    # リクエストの受付、Modelへのデータ格納、画面遷移の制御
│
├── service/
│   └── UserService.java       # ビジネスロジックの実行、Mapperの呼び出し
│
├── mapper/
│   └── UserMapper.java        # MyBatisのインターフェース（SQLの定義）
│
└── model/
    └── User.java              # Lombok（@Data）を使用したユーザーデータ保持用クラス（DTO/Entity）

src/main/resources/
│
└── templates/
    └── user-detail.html       # Thymeleafを使用した表示用HTMLテンプレート
```

---

## 6. データベース仕様（想定）

本アプリケーションが対象とする `users` テーブルの構造は以下の通りです。

### `users` テーブル

| 物理カラム名 | 論理名 | 型 | 制約 | 備考 |
| :--- | :--- | :--- | :--- | :--- |
| `id` | ユーザーID | BIGINT / SERIAL | PRIMARY KEY | 自動採番 |
| `name` | お名前 | VARCHAR(100) | NOT NULL | |
| `email` | メールアドレス | VARCHAR(255) | UNIQUE | |
```