# 프로젝트 소개
이 프로젝트는 현재 서버를 올리기 전 초기 상태로 커밋되었습니다.

## 1. 환경 설정

아래 명령은 Windows PowerShell 기준이며

OAuthExample 프로젝트 루트에서 실행합니다.

Docker Desktop이 실행 중이어야 합니다.

`.env.example` 을 참고하여 프로젝트 루트에 `.env` 파일을 만들고 값을 입력합니다.

## 2. 스프링 프로젝트 빌드

```
./gradlew.bat build -x test

Copy-Item .\build\libs\OAuthExample-0.0.1-SNAPSHOT.jar .\app\OAuthExample.jar -Force

Remove-Item ./build/libs/*.jar
```

## 3. DB 실행

```powershell
docker compose up -d db
docker compose logs -f db
```

`ready for connections` 이 로그 표시되면 준비가 완료된 것입니다.

`Ctrl+C` 로 로그 보기를 종료합니다.

## 4. 앱과 Nginx 실행

```powershell
docker compose up -d --build app nginx
docker compose logs --tail 100 app nginx
```

빌드와 실행이 완료할때까지 대기합니다.

## 5. HTTPS 인증서 발급

Nginx 컨테이너에 접속합니다.

```powershell
docker compose exec nginx bash
```

컨테이너 안에서 실행합니다.
다른 도메인을 사용한다면 아래 도메인을 변경합니다.

```bash
certbot --nginx -d ruhi-backend-06.duckdns.org
exit
```

발급이 성공하면 HTTPS로 접속합니다.