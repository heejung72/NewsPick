# newsPick

관심 키워드를 등록하면 매일 아침 8시에 네이버 뉴스를 검색해 카카오톡으로 보내주는 개인 뉴스 클리핑 봇

## 주요 기능

- **키워드 구독** - 관심 키워드 등록/삭제 (REST API)
- **뉴스 수집** - 네이버 뉴스 검색 API로 최신 뉴스 수집
- **중복 방지** - 이미 전송한 뉴스는 DB에 기록하여 재전송 차단
- **알림 발송** - 카카오톡 나에게 보내기로 뉴스 링크 전달
- **자동 스케줄링** - 매일 오전 8시 자동 실행

## 기술 스택

- Java 17
- Spring Boot 4.0.5
- Spring Data JPA
- MySQL 8
- Naver 뉴스 검색 API
- KakaoTalk 나에게 보내기 API

## 시작하기

### 사전 준비

1. **MySQL** - 로컬에 스키마 생성
   ```sql
   CREATE SCHEMA newsPick DEFAULT CHARACTER SET utf8mb4;
   ```

2. **네이버 API 키** - [네이버 개발자 센터](https://developers.naver.com)에서 애플리케이션 등록 후 `검색` API 사용 신청

3. **카카오톡 액세스 토큰** 발급
   1. [카카오 개발자 콘솔](https://developers.kakao.com)에서 앱 생성
   2. **카카오 로그인** 활성화
   3. 동의항목에서 `talk_message` 추가
   4. [REST API 테스트 도구](https://developers.kakao.com/tool/rest-api/open/get/v2-user-me)로 액세스 토큰 발급

### 설정

`src/main/resources/application.yml`에 각 값을 입력합니다.

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/newsPick?useSSL=false&serverTimezone=Asia/Seoul&characterEncoding=UTF-8
    username: YOUR_DB_USERNAME
    password: YOUR_DB_PASSWORD

naver:
  api:
    client-id: YOUR_NAVER_CLIENT_ID
    client-secret: YOUR_NAVER_CLIENT_SECRET

kakao:
  api:
    access-token: YOUR_KAKAO_ACCESS_TOKEN
```

### 실행

```bash
./gradlew bootRun
```

## API

### 키워드 관리

| 메서드 | 경로 | 설명 |
|--------|------|------|
| `GET` | `/api/keywords` | 등록된 키워드 전체 조회 |
| `POST` | `/api/keywords?keyword={키워드}` | 키워드 등록 |
| `DELETE` | `/api/keywords/{id}` | 키워드 삭제 |

### 예시

```bash
# 키워드 등록
curl -X POST "http://localhost:8080/api/keywords?keyword=기아타이거즈"
curl -X POST "http://localhost:8080/api/keywords?keyword=springboot"

# 키워드 목록 조회
curl http://localhost:8080/api/keywords

# 키워드 삭제
curl -X DELETE http://localhost:8080/api/keywords/1

# 뉴스 즉시 조회 (테스트용)
curl "http://localhost:8080/api/news?keyword=springboot"
```

## 동작 방식

```
매일 08:00
    └── DB에서 키워드 목록 조회
        └── 키워드별 네이버 뉴스 검색 (최신 10건)
            └── NewsLog 테이블과 대조해 신규 뉴스만 필터링
                └── 신규 뉴스 → NewsLog 저장 + 카카오톡 전송
```

## 카카오톡 메시지 예시

```
📰 [newsPick] 기아타이거즈 뉴스
━━━━━━━━━━━━━━━━━━

1. 기아 타이거즈, 시범경기 3연승 질주
   🔗 https://...

2. 외인 투수 영입 완료... 선발진 강화
   🔗 https://...
```

## 주의사항

- 카카오톡 액세스 토큰은 만료 기간이 있습니다. 만료 시 재발급 후 `application.yml`을 업데이트하세요.
- `application.yml`에 API 키, 비밀번호 등 민감 정보가 포함되어 있으므로 `.gitignore`에 추가하거나 환경변수로 관리하는 것을 권장합니다.
