<p align="center">
<a href="https://openjdk.org/" target="_blank"><img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/java/java-original.svg" height="72" alt="Java"></a>
&nbsp;&nbsp;
<a href="https://www.oracle.com/database/" target="_blank"><img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/oracle/oracle-original.svg" height="72" alt="Oracle"></a>
&nbsp;&nbsp;
<a href="https://www.mysql.com/" target="_blank"><img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/mysql/mysql-original.svg" height="72" alt="MySQL"></a>
&nbsp;&nbsp;
<a href="https://www.postgresql.org/" target="_blank"><img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/postgresql/postgresql-original.svg" height="72" alt="PostgreSQL"></a>
&nbsp;&nbsp;
<a href="https://spring.io/" target="_blank"><img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/spring/spring-original.svg" height="72" alt="Spring"></a>
&nbsp;&nbsp;
<a href="https://maven.apache.org/" target="_blank"><img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/maven/maven-original.svg" height="72" alt="Maven"></a>
</p>

<h1 align="center">Stored Framework</h1>

<p align="center">
ストアドプロシージャ／ストアドファンクションを XML 定義だけで呼び出す Java フレームワーク
</p>

<p align="center">
<img src="https://img.shields.io/badge/Java-1.6-ED8B00?logo=openjdk&logoColor=white" alt="Java 1.6">
<img src="https://img.shields.io/badge/Maven-1.x-C71A36?logo=apachemaven&logoColor=white" alt="Maven 1.x">
<img src="https://img.shields.io/badge/Spring-2.5.5-6DB33F?logo=spring&logoColor=white" alt="Spring 2.5.5">
<img src="https://img.shields.io/badge/Struts-2.0.11.1-0B3D91?logo=apache&logoColor=white" alt="Struts 2.0.11.1">
<img src="https://img.shields.io/badge/JAXB-1.0-5382A1" alt="JAXB 1.0">
<br>
<img src="https://img.shields.io/badge/Oracle-10g-F80000?logo=oracle&logoColor=white" alt="Oracle 10g">
<img src="https://img.shields.io/badge/MySQL-5.x-4479A1?logo=mysql&logoColor=white" alt="MySQL 5.x">
<img src="https://img.shields.io/badge/PostgreSQL-8.2-4169E1?logo=postgresql&logoColor=white" alt="PostgreSQL 8.2">
<img src="https://img.shields.io/badge/status-archived-lightgrey" alt="archived">
</p>

---

## :scroll: 発掘エピソード

[OSDN（SourceForge）ミラーサイト](https://ftp.iij.ad.jp/pub/sourceforge.jp/scmarchive/g/storedframework/svn/storedframework/47/104debb3fb9983ef129b2114f9176daea7820e027-c33d-0410-9ac6-8a29e60c177b/)から回収。

SourceForge.jp（のちの OSDN）で公開していた Subversion リポジトリのアーカイブが、IIJ のミラーサーバーに残っていたものを掘り起こしました。
ソースに残る `$Id$` キーワードから、当時の開発の足跡をたどることができます。

| 年 | 出来事 |
|---|---|
| **2005** | プロジェクト開始（`project.xml` の `inceptionYear`） |
| **2006** | Spring Framework 連携モジュール `stored-spring` 誕生 |
| **2007-10-31** | r14 — `readme.txt` にモジュール構成を記す |
| **2009** | Oracle の各種型（STRUCT / ARRAY / LOB / INTERVAL など）を扱う `*Builder` 群を整備 |
| **2009-04-01** | r470 — 確認できる最終リビジョン。ここで開発は止まる |

### :construction: そして頓挫へ — 「この型は何？」

実装は一通り完了していました。それでも、このフレームワークがリリースされることはありませんでした。

Stored Framework は、DB のデータ型ごとに専用の `*Builder` クラスを用意して `CallableStatement` へのバインドを行う設計です。
Oracle 用だけでも、これだけの Builder が並んでいます。

```
ArrayBuilder        BFileBuilder        BinaryDoubleBuilder   BinaryFloatBuilder
BlobBuilder         CharBuilder         ClobBuilder           DateBuilder
IntervalDsBuilder   IntervalYmBuilder   JavaStructBuilder     NumberBuilder
OpaqueBuilder       RawBuilder          RefBuilder            SQLDataBuilder
StructBuilder       TimeStampBuilder    TimeStampLtzBuilder   TimeStampTzBuilder
```

`NUMBER` や `VARCHAR2`、`DATE` なら業務で毎日のように使います。
ところが網羅しようとすると、`BFILE`、`REF`、`MLSLABEL`、`INTERVAL DAY TO SECOND`、`TIMESTAMP WITH LOCAL TIME ZONE` など、**普段の業務ではまず出会わない型**が次々に現れます。

中でも手強かったのが **`OPAQUE`** 型です。
英語のマニュアルを探しても記載は数行しかなく、実質的に未知の型でした。
JDBC ドライバー（`ojdbc14`）を熟読して何とか `OpaqueBuilder` を実装したものの、
**実際にこの型を使ったデータを用意して動作を確かめる手段がありませんでした**。

実装はできた。でも検証できない。
検証できないものをフレームワークとして世に出すわけにはいかず、プロジェクトはここで頓挫しました。

> 型を網羅するという目標そのものが、検証という壁に阻まれた。
> SourceForge のミラーに眠っていたのは、そんな「完成していたのに完成しなかった」フレームワークです。

> [!NOTE]
> `project/readme.txt` には `stored-unit` / `stored-web-struts` と書かれていますが、実際のディレクトリは
> `sample-unit` / `sample-web-struts2` です。Struts 1 → Struts 2 へ移行した名残がそのまま残っています。

---

## :book: 概要

**Stored Framework** は、RDBMS のストアドプロシージャ／ストアドファンクションを Java から呼び出すためのフレームワークです。

JDBC の `CallableStatement` を直接扱う代わりに、

- 呼び出すストアドの **名前・種別・引数の入出力** を `stored-config.xml` に定義
- 戻り値や OUT パラメータ（カーソル）と **Java Bean / Map の対応** を `mapping-config.xml` に定義

するだけで、`{call ...}` / `{? = call ...}` の組み立て、パラメータのバインド、結果セットのマッピングまでをフレームワークが肩代わりします。

DB ごとの差異は **ハンドラ** に閉じ込めており、Oracle / MySQL / PostgreSQL を同じ API で扱えます。
Spring Framework の `JdbcTemplate` 風に使える `StoredRunnerTemplate` / `StoredRunnerDaoSupport` も用意しています。

---

## :building_construction: アーキテクチャ

```
Application / DAO
    │  Parameters に IN / OUT / INOUT を積んで ID 指定で呼び出す
    ▼
StoredRunnerTemplate (stored-spring)          StoredRunner (stored-core)
    │  Spring 連携・DataSource 管理                │  単体実行用の抽象クラス
    └───────────────────────┬──────────────────────┘
                            ▼
              ConfigService (stored-jaxb)
                │  stored-config.xml / mapping-config.xml を JAXB で読み込み
                ▼
              Stored ─ StoredProcedure / StoredFunction (stored-core)
                │  StatementBuilder で CallableStatement を組み立て・実行
                ▼
              DatabaseHandler ─ OracleHandler / MySQLHandler / PostgreSQLHandler
                │  DB 固有の型変換・パラメータ解析・結果セット解析
                ▼
              Binding ─ ResultSetBinding / ParameterBinding
                │  BeanHandler / MapHandler で Bean・Map にマッピング
                ▼
              Oracle / MySQL / PostgreSQL
```

---

## :jigsaw: モジュール一覧

| モジュール | 責務 |
|---|---|
| **project** | マルチプロジェクトのルート。共通ビルド設定と DDL・ストアド定義（各 DB） |
| **stored-core** | コア。`Stored` / `StoredRunner` / `Parameters` / `Binding` / `StatementBuilder` |
| **stored-jaxb** | 設定 XML（`stored.xsd` / `property.xsd`）の JAXB バインディングと読み込みサービス |
| **stored-oracle** | Oracle 用ハンドラ。STRUCT・ARRAY・REF・SQLData・BLOB/CLOB/BFILE・INTERVAL・TIMESTAMP TZ/LTZ・BINARY_FLOAT/DOUBLE など |
| **stored-mysql** | MySQL 用ハンドラ |
| **stored-postgresql** | PostgreSQL 用ハンドラ。ARRAY・bytea・ラージオブジェクト・PGobject など |
| **stored-spring** | Spring 連携。`StoredRunnerFactoryBean` / `StoredRunnerTemplate` / `StoredRunnerDaoSupport` |
| **sample-unit** | 単体実行サンプル（`StoredMain <mysql\|oracle\|postgresql>`） |
| **sample-web-struts2** | Web アプリサンプル（Struts 2 + Spring + Tiles 2） |

---

## :file_folder: ディレクトリ構成

```
storedframework/
├── project/                    # プロジェクトルート（maven multiproject）
│   ├── project.xml / project.properties / maven.xml
│   └── src/
│       ├── schema/             # ddl_{mysql,oracle,postgresql}.sql
│       └── stored/             # 各 DB の select/insert/update/delete/other.sql
├── stored-core/
│   └── src/java/org/stored/
│       ├── sql/                # Stored, StoredProcedure, StoredFunction, StoredRunner
│       │   ├── bind/           # Binding, ResultSetBinding, ParameterBinding, parser/
│       │   ├── handler/        # DatabaseHandler, BeanHandler, MapHandler
│       │   ├── parameter/      # Parameters, InParameter, OutParameter, InOutParameter
│       │   └── statement/      # StatementBuilder
│       ├── util/               # ConfigUtils, ConvertUtils, StoredUtils
│       └── xml/service/        # ServiceLocator, StoredConfigService, MappingConfigService
├── stored-jaxb/
│   └── src/conf/{xsd,xjb}/     # stored.xsd, property.xsd とバインディング定義
├── stored-oracle/              # OracleHandler, OracleBeanHandler, statement/oracle/*Builder
├── stored-mysql/               # MySQLHandler
├── stored-postgresql/          # PostgreSQLHandler, statement/postgresql/*Builder
├── stored-spring/              # StoredRunnerFactoryBean, dao/support/*
├── sample-unit/                # 単体実行サンプル
└── sample-web-struts2/         # Web アプリサンプル
```

---

## :gear: 使い方

### 1. ストアド定義（`stored-config-oracle.xml`）

```xml
<stored-config handler="org.stored.sql.handler.OracleHandler">
    <stored>
        <id>FIND_TEST_VARCHAR</id>
        <type>procedure</type>              <!-- procedure / function -->
        <name>SELECT_PKG.FIND_TEST_TABLE</name>
        <args>out</args>                     <!-- in / out / inout を引数順に -->
        <args>in</args>
        <args>in</args>
        <args>in</args>
        <result>OracleTestTable</result>     <!-- mapping-config の name（省略可） -->
    </stored>
</stored-config>
```

### 2. マッピング定義（`mapping-config-oracle.xml`）

```xml
<mapping-config>
    <stored-mapping name="OracleTestTable"
      type="org.stored.sample.entity.TestTable"
      handler="org.stored.sql.handler.OracleBeanHandler">
        <property-mapping property="id"    column="ID" />
        <property-mapping property="hoge1" column="HOGE1" />
        <property-mapping property="hoge2" column="HOGE2" />
        <property-mapping property="hoge3" column="HOGE3" />
    </stored-mapping>
</mapping-config>
```

### 3. Spring 設定（`applicationContext.xml`）

```xml
<bean id="storedRunner" class="org.stored.spring.StoredRunnerFactoryBean">
  <property name="configLcation"><value>/WEB-INF/stored/stored-config-${database.type}.xml</value></property>
  <property name="mappingLcation"><value>/WEB-INF/stored/mapping-config-${database.type}.xml</value></property>
</bean>

<bean id="testTableDao" class="org.stored.sample.dao.TestTableDaoImpl">
  <property name="storedRunnerResource"><ref bean="storedRunner"/></property>
  <property name="dataSource"><ref bean="dataSource"/></property>
</bean>
```

### 4. DAO からの呼び出し

```java
Parameters parameters = new Parameters();
parameters.out(null, OracleTypes.CURSOR);                 // OUT: 結果カーソル
parameters.in(null, hoge1, Types.VARCHAR);                // IN
parameters.in(null, hoge2, Types.VARCHAR);
parameters.in(null, hoge3, Types.VARCHAR);

List<TestTable> list = getStoredRunnerTemplate().queryForList("FIND_TEST_VARCHAR", parameters);
```

`StoredRunnerOperations` が提供する操作は次の 3 つです。

| メソッド | 用途 |
|---|---|
| `queryForList(id, parameters)` | カーソル等の結果をマッピングして `List` で取得 |
| `queryForObject(id, parameters)` | 結果を 1 件のオブジェクトとして取得 |
| `execute(id, parameters)` | 更新系ストアドの実行 |

Oracle のオブジェクト型は、配列のまま `parameters.in("TEST_OBJ", values, OracleTypes.STRUCT)` と渡すほか、
`OracleObjectTypeData` を使って SQLData として渡すこともできます。

---

## :package: 主要パッケージ

| パッケージ | バージョン | 用途 |
|---|---|---|
| `jaxb-ri` / `jaxb-xjc` | 1.0 | 設定 XML のバインディング生成 |
| `commons-dbutils` | 1.1 | コネクション・ステートメントのクローズ処理 |
| `commons-beanutils` | 1.7.0 | Bean プロパティへのマッピング |
| `commons-logging` / `log4j` | 1.1 / 1.2.13 | ロギング |
| `spring` | 2.5.5 | DI・DAO サポート（stored-spring） |
| `ojdbc14` / `orai18n` | 10.2.0.1.0 | Oracle JDBC ドライバー |
| `mysql-connector-java` | 5.1.5 | MySQL JDBC ドライバー |
| `postgresql` | 8.2-506.jdbc3 | PostgreSQL JDBC ドライバー |
| `struts2-core` / `tiles` | 2.0.11.1 / 2.0.4 | Web サンプル（sample-web-struts2） |

---

## :rocket: セットアップ（当時の手順）

> [!WARNING]
> ビルドは **Maven 1.x**（`project.xml` / `maven.xml` / `project.properties`）を前提としています。
> 現行の Maven 3 系ではそのままビルドできないため、動かす場合は `pom.xml` への移行が必要です。
> また `ojdbc14` などは Maven Central から取得できないため、別途ローカルリポジトリへの登録が必要です。

### 1. スキーマとストアドの作成

対象 DB に応じて、以下を順に流し込みます。

```bash
# 例: Oracle
project/src/schema/ddl_oracle.sql
project/src/stored/oracle/{select,insert,update,delete,other}.sql

# サンプル用
sample-unit/src/schema/oracle/{sequence,type,table}.sql
sample-unit/src/stored/oracle/stored.sql
```

### 2. ビルド

```bash
cd project
maven multiproject:install
```

### 3. 単体サンプルの実行

`sample-unit/src/resources/stored-config-<db>.xml` に定義したストアドをすべて実行します。

```bash
java org.stored.sample.StoredMain oracle      # mysql / postgresql も可
```

### 4. Web サンプル

`sample-web-struts2/src/webapp/WEB-INF/database.properties` で接続先と `database.type` を設定し、
WAR を Tomcat 5.5 などのサーブレットコンテナにデプロイします。

---

## :bust_in_silhouette: 作者

**Satoshi Nagashiba** — Copyright (C) 2005-2009 Satoshi Nagashiba, All Rights Reserved.
