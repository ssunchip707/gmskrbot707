# 리소스팩 프리셋 (플러그인 연동용)

플러그인에서 커스텀 아이템을 만들 때 그대로 복사해서 쓸 수 있는 최소 구성 리소스팩입니다.
자세한 개념 설명은 저장소 루트의 `docs/resourcepack-guide.html`을 참고하세요.

## 구조

```
resourcepack-preset/
├── pack.mcmeta
├── pack.png
└── assets/minecraft/
    ├── textures/item/custom/       ← 이미지(.png)는 여기
    │   ├── ruby_sword.png
    │   ├── elixir_potion.png
    │   └── ancient_rune.png
    └── models/item/
        ├── diamond_sword.json      ← 바닐라 아이템에 overrides 추가
        ├── stick.json
        ├── paper.json
        └── custom/                 ← 실제 커스텀 모델
            ├── ruby_sword.json
            ├── elixir_potion.json
            └── ancient_rune.json
```

## 포함된 예제 3종

| 베이스 아이템 | custom_model_data | 용도 | 텍스처 |
|---|---|---|---|
| `DIAMOND_SWORD` | 100001 | 근접 무기 (스탯/공격 유지) | `ruby_sword.png` |
| `STICK` | 100002 | 완전 커스텀 소모품/스킬 아이템 | `elixir_potion.png` |
| `PAPER` | 100003 | GUI 아이콘, 퀘스트/재화 아이템 | `ancient_rune.png` |

## 사용법

1. 이 폴더(`resourcepack-preset/`) 안의 파일들을 그대로 zip으로 압축합니다.
   (압축했을 때 `pack.mcmeta`가 zip 최상위에 바로 보여야 합니다.)
2. 서버의 웹 호스팅 경로 또는 `server.properties`의 `resource-pack` 항목에 등록합니다.
3. `plugin-example/CustomItems.java`를 참고해 플러그인에서 동일한 `custom_model_data` 값으로 아이템을 지급합니다.
4. 새 아이템을 추가할 때는:
   - `textures/item/custom/`에 16x16(또는 32/64 배수) PNG 추가
   - `models/item/custom/`에 해당 텍스처를 참조하는 모델 json 추가
   - 베이스 아이템의 `overrides` 배열에 새 `custom_model_data` 값 → 새 모델 매핑 추가
   - 플러그인 코드에서 같은 숫자로 `setCustomModelData()` 호출

## 버전 참고

`pack.mcmeta`의 `pack_format`은 1.21 기준(34)으로 맞춰뒀고, `supported_formats`로 1.15~1.21.5 범위를 넓게 허용합니다.
서버 버전이 다르면 pack_format 값을 [Minecraft Wiki – Pack format](https://minecraft.wiki/w/Pack_format)에서 확인해 맞춰주세요.
1.21.4+ 서버라면 `overrides` 대신 `ItemStack`의 `ITEM_MODEL` 데이터 컴포넌트를 쓰는 신형 방식도 가능합니다(코드 예제 주석 참고).
