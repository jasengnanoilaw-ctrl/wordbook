# 단어장 (Korean - Myanmar - English Wordbook)

## 개발 목표
한국어 단어를 미얀마어, 영어와 함께 저장하고 퀴즈로 학습하는 웹사이트

## 핵심 기능
- 단어 등록 / 조회 / 수정 / 삭제 (CRUD)
- 단어 검색
- 암기 완료 체크 및 개수 표시
- 단어별 메모 (댓글) 등록 / 삭제
- 한국어 - 영어 퀴즈
- REST API (`/api/words`)
- 저장 / 수정 / 삭제 알림 메시지 (Flash message)

## 기술 스택
- Java 21, Spring Boot
- Spring Data JPA, H2 Database
- Mustache, Bootstrap 5, Lombok

## 시스템 구성
Browser → Controller → Service → Repository → H2 Database

## 실행 방법
1. IntelliJ에서 프로젝트 열기
2. WordbookApplication 실행
3. http://localhost:8080 접속q