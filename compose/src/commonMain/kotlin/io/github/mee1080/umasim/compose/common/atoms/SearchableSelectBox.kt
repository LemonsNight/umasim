package io.github.mee1080.umasim.compose.common.atoms

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon

/**
 * 可输入筛选的下拉框。
 *
 * 输入文字会同时按 [filterText] 过滤选项，选中后回填显示文字并收起；
 * 未选中就关闭时恢复当前已选项。内部值始终由 onSelect 决定，不受输入文字影响。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> SearchableSelectBox(
    items: List<T>,
    selectedItem: T?,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
    outlined: Boolean = false,
    label: @Composable (() -> Unit)? = null,
    itemToString: (T) -> String = { it.toString() },
    filterText: (T) -> String = itemToString,
    itemToMenuContent: @Composable (T) -> Unit = { Text(itemToString(it)) },
) {
    var expanded by remember { mutableStateOf(false) }
    var input by remember { mutableStateOf(selectedItem?.let(itemToString) ?: "") }

    LaunchedEffect(selectedItem) {
        if (!expanded) {
            input = selectedItem?.let(itemToString) ?: ""
        }
    }

    val filteredItems = remember(input, items, filterText) {
        val query = input.trim()
        if (query.isEmpty()) {
            items
        } else {
            items.filter { filterText(it).contains(query, ignoreCase = true) }
        }
    }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = modifier,
    ) {
        val textFieldModifier = Modifier
            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryEditable)
            .pointerHoverIcon(PointerIcon.Text, overrideDescendants = true)
        val trailingIcon: @Composable () -> Unit = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) }

        if (outlined) {
            OutlinedTextField(
                value = input,
                onValueChange = {
                    input = it
                    if (!expanded) expanded = true
                },
                label = label,
                trailingIcon = trailingIcon,
                colors = ExposedDropdownMenuDefaults.textFieldColors(),
                modifier = textFieldModifier,
            )
        } else {
            TextField(
                value = input,
                onValueChange = {
                    input = it
                    if (!expanded) expanded = true
                },
                label = label,
                trailingIcon = trailingIcon,
                colors = ExposedDropdownMenuDefaults.textFieldColors(),
                modifier = textFieldModifier,
            )
        }

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
                input = selectedItem?.let(itemToString) ?: ""
            },
        ) {
            if (filteredItems.isEmpty()) {
                DropdownMenuItem(
                    text = { Text("沒有符合的項目") },
                    onClick = {},
                    enabled = false,
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                )
            } else {
                filteredItems.forEach { item ->
                    DropdownMenuItem(
                        text = { itemToMenuContent(item) },
                        onClick = {
                            input = itemToString(item)
                            onSelect(item)
                            expanded = false
                        },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                    )
                }
            }
        }
    }
}
