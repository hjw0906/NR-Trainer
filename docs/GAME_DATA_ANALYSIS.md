# Nuclear Radioman 0.5.0 - 확인된 자료와 미확인 사항

이 문서는 APK에서 추출된 `NR_Trainer_Analysis_Pack.zip`의 자료를 바탕으로 작성했습니다.

## 확인된 데이터 파일

### `assets/data/settings.json`

확인된 설정 키:

- `schema`: 1
- `free_time_real_seconds`: 720.0
- `max_message_characters`: 240
- `archive_limit`: 64
- `comment_limit`: 32
- `locale`: `ko`
- `frequency_mhz`: 91.7
- `calendar_start`: `2076-01-01T00:00:00`

이 파일은 앱/게임 설정 자료로 확인되며 플레이어 세이브라고 단정할 수 없습니다.

### `assets/data/expedition.json`

탐사 콘텐츠에 다음과 같은 항목이 포함되어 있습니다.

- 목적지: `euljiro`
- 출발 이동 시간: 35분
- 귀환 이동 시간: 40분
- 경로: 4
- 마감: 1140
- 초기 상태값으로 health 100, exposure 0, charges 3, condition 72, range 1
- 행동/작업 시간과 보상, 워크숍 회복/수리 비용
- 지각 페널티, 일일 마모, 노출 간격, 경비 강도, 피로 임계값

위 값은 탐사 콘텐츠/초기 설정 데이터의 일부이며, 현재 플레이어 세이브에 저장된 값이라는 증거는 없습니다.

### `assets/data/hoehyeon.json`

회현 관련 탐사/장소 데이터에 이동 시간, 경로, 좌표/지점, 상점 보급품, 수리품, 이벤트 선택지 등이 들어 있습니다. 이 또한 콘텐츠 정의 데이터로 취급합니다.

### 스크립트 메타데이터

`assets/.godot/global_script_class_cache.cfg`에서 다음과 같은 클래스 이름이 확인됩니다.

- RadioAudience
- BroadcastDesk
- EuljiroDepot
- RadioDesk
- RadioDictation
- FieldDesk
- FieldTrip
- HoehyeonMarket
- ListenerRelay
- RadioShift
- StationData
- StationGeometry
- StationSave
- RadioStudio

추출된 `.gdc` 파일은 컴파일된 GDScript이므로 현재 자료만으로 원본 소스의 전체 로직이나 저장 필드 구조를 확정하지 않습니다.

## 아직 확인되지 않은 사항

- 실제 플레이어 저장 파일의 정확한 위치
- 실제 저장 파일의 정확한 이름 및 스키마
- 저장 파일을 게임 내에서 가져오는 공식 기능 유무
- 체력/자원/청취자/신뢰도 값이 실제 세이브에 어떤 키로 기록되는지
- 저장 데이터에 체크섬/버전 검증/암호화가 적용되는지
- 수정된 파일이 게임에서 정상적으로 로드되는지

## 앱 구현 결정

위 미확인 항목을 임의로 채우지 않기 위해, NR Trainer 0.1.0은 사용자가 선택한 JSON의 실제 scalar 필드를 편집하는 범용 편집기로 구현했습니다. 추후 실제 세이브 샘플과 스키마가 확보되면 전용 트레이너 화면과 검증 로직을 추가할 수 있습니다.
