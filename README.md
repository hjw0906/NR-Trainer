# NR Trainer (Android)

Nuclear Radioman 0.5.0용 **JSON 저장 파일 편집 보조 앱**의 Android Studio/Gradle 프로젝트입니다.

> 중요: 현재 APK에서 추출한 자료만으로는 실제 플레이어 세이브의 형식·경로·필드가 확인되지 않았습니다. 첨부 분석 자료에서 확인되는 `settings.json`, `expedition.json`, `hoehyeon.json` 등은 게임 설정/콘텐츠 자료이며 실제 플레이 세이브라고 단정할 수 없습니다. 이 앱은 사용자가 직접 선택한 JSON 파일의 숫자 및 불리언 값을 편집하는 범용 편집기입니다. 실제 세이브가 JSON이고 게임에서 다시 불러올 수 있는 경우에만 게임 진행 데이터에 적용할 수 있습니다.

## 구현된 기능

- Android Storage Access Framework로 사용자가 직접 JSON 파일 선택
- JSON 객체/배열 파싱 및 중첩 숫자·불리언 필드 탐색
- 필드 경로 검색
- 숫자 값 직접 편집
- 불리언 값 전환
- 원본 파일을 별도 파일로 백업
- 수정된 데이터를 새 JSON 파일로 내보내기
- 원본 파일을 자동으로 덮어쓰지 않음
- 외부 저장소 전체 권한이나 루트 권한을 요구하지 않음
- 오프라인 동작

## 아직 구현/확인되지 않은 항목

- 게임 프로세스 메모리 조작 및 실시간 치트
- 다른 앱의 비공개 저장공간 접근
- 실제 게임 세이브의 구조 및 무결성/서명 방식
- 게임 내부의 세이브 가져오기 기능
- 게임에서 실제로 사용되는 체력/자원/청취자/신뢰도 필드 자동 식별
- 암호화 또는 바이너리 세이브 편집

현재 제공된 분석 패키지에는 Godot 컴파일 스크립트(`.gdc`)와 게임 데이터 JSON이 포함되어 있지만, 실제 세이브 파일은 확인되지 않았습니다. 그러므로 앱은 확인되지 않은 키 이름을 임의로 가정하지 않습니다.

## GitHub에서 APK 빌드하기

1. 이 프로젝트 ZIP을 압축 해제합니다.
2. 압축 해제된 `NR-Trainer-Android` 폴더의 **내용물 전체**를 GitHub 저장소 최상위(root)에 업로드합니다. `app/`, `build.gradle.kts`, `settings.gradle.kts`, `.github/`가 저장소 최상위에 보여야 합니다.
3. GitHub 저장소의 **Actions** 탭으로 이동합니다.
4. `Build NR Trainer APK` 워크플로를 선택합니다.
5. **Run workflow**를 누릅니다. `main` 또는 `master`에 push해도 자동 실행됩니다.
6. 완료된 실행을 열고 하단 **Artifacts**에서 `NR-Trainer-debug-apk`를 다운로드합니다.
7. ZIP을 풀면 `app-debug.apk`가 있습니다. Android에서 설치 시 출처를 알 수 없는 앱 설치 권한을 허용해야 할 수 있습니다.

워크플로는 JDK 17과 Gradle 8.9를 사용하며 Android Gradle Plugin 8.7.3, Kotlin 2.0.21, compileSdk 35로 빌드합니다.

## 사용 방법

1. 앱에서 `파일 불러오기`를 누릅니다.
2. 사용자가 접근할 수 있는 JSON 파일을 직접 선택합니다.
3. 검색창에서 `health`, `ration`, `audience` 등 필드명을 검색합니다. 실제 파일에 해당 필드가 있어야 결과가 표시됩니다.
4. 숫자 입력 또는 불리언 토글로 값을 수정합니다.
5. 필요하면 `원본 백업`으로 원본 바이트를 별도 파일에 보관합니다.
6. `변경값 내보내기`를 눌러 새 JSON 파일로 저장합니다.
7. 게임이 공식적으로 저장 파일 가져오기를 지원하는 경우에만 게임 안에서 가져오기를 시도합니다.

## 기술 메모

- 네이티브 Android Activity 및 기본 Android UI 위젯 사용
- JSON 처리는 Android 기본 `org.json` 사용
- 파일 접근은 `ACTION_OPEN_DOCUMENT` / `ACTION_CREATE_DOCUMENT` 사용
- 파일 편집은 앱 메모리 내 복사본에 적용하며 원본 파일은 자동 변경하지 않음
- 한 화면에 표시하는 필드는 최대 800개입니다.

## 프로젝트 구조

```text
NR-Trainer-Android/
├── .github/workflows/build-apk.yml
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/nrtrainer/app/MainActivity.kt
│       └── res/values/styles.xml
├── analysis/reference-assets/  # APK에서 추출한 분석 참고 자료
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```
