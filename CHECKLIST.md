# RESTYLING-CHECKLIST.md

## Инструкция

Перед началом работы скопируй этот файл в `/tmp/<slug>/CHECKLIST.md`.
По мере выполнения отмечай каждый пункт: `[x]` — сделано, `[-]` — не применимо (проект не имеет подходящих элементов).
В конце убедись, что все ★ mandatory отмечены как `[x]`.

## Mandatory ★

- [ ] **App Icon** — сгенерирован через Leonardo AI, сохранён как `res/drawable/icon.png`
- [ ] **Color Theme** — запущен `generate-colors-dual.sh`, тема применена, hardcoded цвета заменены на `colorScheme` токены
- [ ] **List type swap** — тип списка изменён (Large↔Small, Grid→Column)
- [ ] **Pager Slides** — контент заменён, кол-во слайдов 3–5, индикатор рестайлен
- [ ] **Text Content** — все видимые строки заменены (не перефразированы!), mock-данные обновлены

## Highly Desirable ★★

- [ ] **TopAppBar** — заменён на `CenterAlignedTopAppBar`, цвета из `colorScheme`
- [ ] **Title relocation** — заголовки перемещены (TopAppBar ↔ body)
- [ ] **Content header** — баннер рестайлен или добавлен
- [ ] **Section reorder** — порядок секций на экранах изменён
- [ ] **Horizontal ↔ Vertical swap** — `LazyRow` ↔ вертикальный layout
- [ ] **Alignment flip** — выравнивание изменено

## Required (всё остальное)

- [ ] **List Items & Cards** — тип карточки изменён (Card ↔ OutlinedCard/ElevatedCard), углы ±12dp, акцент-элемент добавлен
- [ ] **Typography** — заголовки Bold/ExtraBold, размеры скорректированы, letterSpacing на кнопках
- [ ] **Buttons & Actions** — тип кнопки изменён, форма pill/rounded, Icon + Label
- [ ] **Images & Icons** — иконки заменены на другие, стиль унифицирован (Rounded/Outlined), drawable→URL миграция
- [ ] **Dialogs** — shape ≥16dp, цвета из colorScheme, confirm → FilledTonalButton
- [ ] **Settings Screen** — лишнее удалено (support/help/contact), имя + версия сохранены
- [ ] **Splash Screen** — используется `painterResource(R.drawable.icon)`

## Итоговая проверка

- [ ] Все mandatory ★ отмечены `[x]`
- [ ] `quality-check.sh` прошёл с ERRORS = 0
- [ ] Нет hardcoded цветов в Composables (всё через `MaterialTheme.colorScheme`)
- [ ] WCAG контраст ≥ 4.5:1 для всего текста
- [ ] Навигация, ViewModels, DataStores, state management не тронуты
- [ ] Все Unsplash/Pexels URL уникальны (нет повторов)
