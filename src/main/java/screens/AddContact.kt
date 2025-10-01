package screens
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

val sampleContacts1 = mutableStateListOf(
    Contact(1, "Nguyen Van A", "0123456789"),
    Contact(2, "Le Thi B", "0987654321"),
    Contact(3, "Tran Van C", "0121987654")
)
@Composable
fun AddContactScreen (
    onBack: () -> Unit
) {
    var name by remember { mutableStateOf(TextFieldValue()) }
    var phoneNumber by remember { mutableStateOf(TextFieldValue()) }
    var showDialogDuplicate by remember { mutableStateOf(false) }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        TopBar()
        Spacer(modifier = Modifier.height(40.dp))
        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Tên liên hệ") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )
        TextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            label = { Text("Số điện thoại") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )
        // Add contact button
        Row {
            Button(
                onClick = { onBack()},
                modifier = Modifier.padding(8.dp)
            ) {
                Text(text = "Hủy")
            }
            Button(
                onClick = {
                    when {
                        name.text.isBlank() || phoneNumber.text.isBlank() -> {
                            showDialogDuplicate = true
                        }
                        !isPhoneNumber(phoneNumber.text) -> {
                            showDialogDuplicate = true
                        }
                        isDuplicate(name.text, phoneNumber.text) -> {
                            showDialogDuplicate = true
                        }
                        else -> {
                            val newContact = Contact(
                                id = (sampleContacts.maxOfOrNull { it.id } ?: 0) + 1,
                                name = name.text,
                                phoneNumber = phoneNumber.text
                            )
                            sampleContacts.add(newContact)
                            name = TextFieldValue("")
                            phoneNumber = TextFieldValue("")
                            onBack()
                        }
                    }
                },
                modifier = Modifier.padding(8.dp)
            ) {
                Text("Thêm liên hệ")
            }

        }
        if (showDialogDuplicate) {
            AlertDialog(
                onDismissRequest = { showDialogDuplicate = false },
                confirmButton = {
                    TextButton(onClick = { showDialogDuplicate = false }) {
                        Text("Đóng")
                    }
                },
                title = { Text("Thông báo") },
                text = { Text("Số điện thoại không hợp lệ!") }
            )
        }
    }
}

fun isPhoneNumber(phoneNumber: String): Boolean{
    val regex = Regex("^0[0-9]{9}$")
    return regex.matches(phoneNumber)
}

fun isDuplicate(name: String, phone: String): Boolean{
    return sampleContacts.any { it.name.equals(name, ignoreCase = true) } || sampleContacts.any { it.phoneNumber == phone }
}

