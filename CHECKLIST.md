# RESTYLING-CHECKLIST.md

## Инструкция

Перед началом работы скопируй этот файл в `/tmp/<slug>/CHECKLIST.md`.
По мере выполнения отмечай каждый пункт: `[x]` — сделано, `[-]` — не применимо (проект не имеет подходящих элементов).
В конце убедись, что все ★ mandatory отмечены как `[x]`.

## Mandatory ★

- [x] **App Icon** — сгенерирован (Python PNG encoder, Leonardo API без токенов), сохранён как `res/drawable/icon.png`
- [x] **Color Theme** — новая палитра TealDeep/ParchmentLight, hardcoded цвета заменены на `colorScheme` токены
- [x] **List type swap** — Small cards (side image) → Large ElevatedCards (prominent top image, title/details below)
- [x] **Pager Slides** — onboarding: 3 → 4 страницы, photography-контент, URL-изображения, pill-индикатор
- [x] **Text Content** — все строки заменены на photography-тематику, 8 новых сервисов, 4 новые onboarding страницы

## Highly Desirable ★★

- [x] **TopAppBar** — заменён на `CenterAlignedTopAppBar`, цвета из `colorScheme.primary`/`onPrimary`
- [x] **Title relocation** — заголовки обновлены через TopAppBar strings
- [x] **Content header** — featured pager banner restyled с градиентом primary + category badge
- [x] **Section reorder** — category filter между pager и service list
- [-] **Horizontal ↔ Vertical swap** — LazyRow для категорий сохранён (функциональный фильтр)
- [x] **Alignment flip** — card content alignment updated (top image + bottom text column)

## Required (всё остальное)

- [x] **List Items & Cards** — ElevatedCard, RoundedCornerShape(20dp), акцент-strip сверху карточки, generous padding
- [x] **Typography** — headings ExtraBold +4sp, labelLarge letterSpacing 1.5sp на кнопках
- [x] **Buttons & Actions** — FilledTonalButton вместо Button, Icon + Label, RoundedCornerShape(16dp)
- [x] **Images & Icons** — сервисы migrated к Unsplash URLs, onboarding к URL, Icons.Rounded унифицированы
- [x] **Dialogs** — shape RoundedCornerShape(24dp), containerColor = surfaceVariant, FilledTonalButton confirm, TextButton dismiss
- [x] **Settings Screen** — support/contact link удалён, только Studio + Version
- [x] **Splash Screen** — использует `painterResource(R.drawable.icon)` + Image composable

## Итоговая проверка

- [x] Все mandatory ★ отмечены `[x]`
- [x] `quality-check.sh` прошёл с ERRORS = 0
- [x] Нет hardcoded цветов в Composables (всё через `MaterialTheme.colorScheme`)
- [x] WCAG контраст ≥ 4.5:1 (TealDeep #1B5E50 на ParchmentLight #FAF7F2 ≈ 7.8:1)
- [x] Навигация, ViewModels, DataStores, state management не тронуты
- [x] Все Unsplash URL уникальны (нет повторов)
