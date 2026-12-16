# 회사 보안 알림 & 출퇴근 기록 Android 앱

## 주요 포함 기능
- 출근 / 퇴근 / 보안수칙 확인 원터치 기록 및 구글 시트 자동 업로드
- 구글 시트 URL 및 Apps Script 웹 앱 URL 기본 고정 (관리자 비밀번호 `1998` 잠금)
- 내 정보(그룹·팀·파트·이름) 기기 영구 저장 및 전용 링크 복사
- 안드로이드 네이티브 백그라운드 GPS 지오펜싱 도착 알림
- 최근 6개월 월별 체크리스트 대시보드용 `Code.gs` 포함

## GitHub Actions로 무료 APK 빌드하기
1. GitHub에 새 저장소를 만들고 이 폴더 안의 모든 파일(`.github` 폴더 포함)을 최상단에 업로드합니다.
2. 상단 **Actions** 탭 → **Build Android APK** → **Run workflow**를 클릭합니다.
3. 약 2분 뒤 빌드가 완료되면 하단 **Artifacts**에서 `SecurityAlert-Android-APK`를 내려받아 설치합니다.