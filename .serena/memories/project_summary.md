
# プロジェクト概要

このプロジェクトは、Spring Bootを使用したタスク管理Webアプリケーションです。

## 技術スタック

- Java 21
- Spring Boot 3.5.7
- Spring MVC (Web)
- Thymeleaf
- H2 Database
- MyBatis
- Testcontainers
- Lombok
- Maven

## アーキテクチャ

このプロジェクトは、4つのモジュールで構成されるレイヤードアーキテクチャを採用しています。

- `presentation`: プレゼンテーション層。Web層（コントローラー、ビューなど）を担当します。
- `application`: アプリケーション層。ユースケースを実装し、ドメイン層を調整します。
- `domain`: ドメイン層。アプリケーションの核心となるビジネスロジック（エンティティ、ドメインサービスなど）を実装します。
- `infrastructure`: インフラストラクチャー層。データベースアクセスや外部サービス連携など、技術的な関心事を担当します。
