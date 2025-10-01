package screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(

) {
    TopAppBar(
        title ={ Text("Danh Bạ Điện Thoại")},
        navigationIcon = {
            IconButton(onClick = { /* Xử lý nút quay lại */ }) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Quay lại"
                )
            }
        },
        modifier = Modifier.background(Color.Blue)
    )
}

data class Contact(val id: Int, val name: String, val phoneNumber: String)

val sampleContacts = mutableStateListOf(
    Contact(1, "Nguyen Van A", "0123456789"),
    Contact(2, "Le Thi B", "0987654321"),
    Contact(3, "Tran Van C", "0121987654")
)

@Composable
fun ContactListScreen(
    context: Context,
    onAddContactClick: () -> Unit
) {
    // val context= LocalContext.current
    var selectedContact by remember { mutableStateOf<Contact?>(null) }
    var searchText by remember { mutableStateOf(TextFieldValue()) }

    val filteredContacts = sampleContacts.filter {
        it.name.contains(searchText.text, ignoreCase = true) ||
                it.phoneNumber.contains(searchText.text)
    }
    Box {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            //Thanh ứng dụng
            TopBar()
            // Text("Danh Bạ Điện Thoại", fontSize = 24.sp, modifier = Modifier.padding(bottom = 16.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    label = { Text("Nhập để tìm kiếm") },
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp)
                )
            }

            // Contact list section
            LazyColumn(modifier = Modifier.weight(1f)) {
                val contactsToShow = if (searchText.text.isEmpty()) {
                    sampleContacts
                } else {
                    filteredContacts
                }
                items(contactsToShow.size) { index ->
                    val contact = contactsToShow[index]
                    var expanded by remember { mutableStateOf(false) }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                            .clickable { selectedContact = contact },
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = contact.name, fontSize = 18.sp)
                        Text(text = contact.phoneNumber, fontSize = 16.sp)
                        Box{
                            IconButton(onClick = { expanded = true }) {
                                Icon(
                                    imageVector = Icons.Default.MoreVert, // ⋮ icon mặc định
                                    contentDescription = "More options",
                                )
                            }
                            DropdownMenu(
                                expanded = expanded,
                                onDismissRequest = {expanded = false}
                            ) {
                                DropdownMenuItem(
                                    text = {Text("Sửa")},
                                    onClick = {
                                        expanded = false
                                    }
                                )
                                DropdownMenuItem(
                                    text = {Text("Xoá")},
                                    onClick = {
                                        sampleContacts.remove(contact)
                                        expanded = false
                                    }
                                )
                            }
                        }

                    }
                }

            }

        }
        //Them lien he
        Button(
            onClick = { onAddContactClick() },
            shape = CircleShape,
            modifier = Modifier
                .align(Alignment.BottomEnd) // căn ở góc phải dưới
                .padding(end = 16.dp, bottom = 80.dp) // đẩy nút lên cao hơn
                .size(70.dp)
        ) {
            Text("+", fontSize = 28.sp)
        }

    }
    // Contact Detail Dialog
    if (selectedContact != null) {
        AlertDialog(
            onDismissRequest = { selectedContact = null },
            confirmButton = {
                TextButton(onClick = { selectedContact = null }) {
                    Text("Đóng")
                }
                //thêm nút gọi vào hộp thoại để thực hiện chức năng gọi, nhưng chưa được
                TextButton(onClick = { makeCall(context,
                    phoneNumber = selectedContact?.phoneNumber.toString())  }) {
                    Text("Gọi")
                }
            },

            title = { Text("Chi tiết Liên Hệ") },
            text = {
                Column {
                    Text("Tên: ${selectedContact?.name}")
                    Text("Số điện thoại: ${selectedContact?.phoneNumber}")
                }
            }
        )
    }
}

fun makeCall(context: Context, phoneNumber: String) {
    val intent = Intent(Intent.ACTION_DIAL)
    intent.data = Uri.parse("tel:$phoneNumber")
    context.startActivity(intent)
}





