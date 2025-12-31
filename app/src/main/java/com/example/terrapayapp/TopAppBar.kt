package com.example.terrapayapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DisplayMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.time.ExperimentalTime


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearnTopAppBar(modifier: Modifier = Modifier) {

    Column(modifier = Modifier.fillMaxSize()) {

        TopAppBar(title = {
            Row(modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Image(
                    painter = painterResource(R.drawable.chevron_left),
                    contentDescription = "chevron_left",
                    modifier = Modifier.size(24.dp)
                )

                Image(
                    painter = painterResource(R.drawable.terrapay_logo),
                    contentDescription = "terrapay_logo",
                    modifier = Modifier.size(100.dp, 19.dp)
                )

                Image(
                    painter = painterResource(R.drawable.question_mark_circle),
                    contentDescription = "question_mark_circle",
                    modifier = Modifier.size(24.dp)
                )
            }
        }, colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.LightGray))

        Spacer(modifier = Modifier.height(18.dp))


        Row() {
            Text(text = "User Details", fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(8.dp))
        }

        Spacer(modifier = Modifier.height(18.dp))

        var firstName by remember { mutableStateOf("") }
        var lastName by remember { mutableStateOf("") }



        Column(modifier = Modifier.padding(8.dp)) {
            Text("First Name", fontSize = 12.sp, fontWeight = FontWeight.Normal)

            Spacer(modifier = Modifier.height(4.dp))

            OutlinedTextField(value = firstName, onValueChange = {
                firstName = it
            }, label = {
                Text("Enter First Name")
            }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(30.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(modifier = Modifier.padding(10.dp)) {
            Text("Last Name", fontSize = 12.sp, fontWeight = FontWeight.Normal)

            Spacer(modifier = Modifier.height(4.dp))

            OutlinedTextField(value = lastName, onValueChange = {
                lastName = it
            },label = {
                Text("Enter Last Name")
            }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(30.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(modifier = Modifier.padding(10.dp)) {

            Text("Date of Birth", fontSize = 12.sp, fontWeight = FontWeight.Normal)

            Spacer(modifier = Modifier.height(4.dp))

            OutlinedTextField(value = "", onValueChange = {
                //
            }, label = {
                Text("DD/MM/YYYY")
            }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(30.dp))
        }





        var nationality by remember {mutableStateOf("")}

        Column(modifier = Modifier.padding(10.dp)) {
            Text("Nationality", fontSize = 12.sp, fontWeight = FontWeight.Normal)

            Spacer(modifier = Modifier.height(4.dp))

            OutlinedTextField(value = nationality, onValueChange = {
                nationality = it
            }, label = {
                Text("Select Nationality")
            }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(30.dp))
        }







    } // main column
}


/*
@Composable
fun CountryName(modifier: Modifier = Modifier, country: Country? = null, onCountrySelected: (Country) -> Unit = {}) {

    var showCountriesBottomSheet by remember { mutableStateOf(false) }
    var selectedCountry: Country? by remember { mutableStateOf(country)}

    Row(modifier = Modifier.fillMaxWidth().clickable {
        showCountriesBottomSheet = ! showCountriesBottomSheet

    }.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {

        Text("Select country")
    }

}
 */





@OptIn(ExperimentalMaterial3Api::class, ExperimentalTime::class)
@Composable
fun CustomDatePicker(modifier: Modifier = Modifier) {

    var isDatePickerOpen by remember { mutableStateOf(false)}



    val initialDateMillis = LocalDate(2025 ,9, 25).atStartOfDayIn(TimeZone.UTC).toEpochMilliseconds()

    val state = rememberDatePickerState(
        initialSelectedDateMillis = initialDateMillis,
        initialDisplayMode = DisplayMode.Input,
//        selectableDates = PresentOrFutureSelectableDates
    )


    if(isDatePickerOpen) {
        DatePickerDialog(
            onDismissRequest = {
                isDatePickerOpen = false
            },
            confirmButton = {
                TextButton(onClick = {
                    isDatePickerOpen = false
                }) {
                    Text("select")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    isDatePickerOpen = false
                }) {
                    Text("cancel")
                }
            },
            content = {
                DatePicker(
                    state = state,
                    showModeToggle = true,    // like switch between DatePicker and Write DateManual.
                    title = {
                        Text("Date Of Birth", modifier = Modifier.padding(10.dp))

                    }
                )
            }
        )
    }

    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {


        Button(onClick = {
            isDatePickerOpen = true
        }) {
            Text("Choose date")
        }

        Text("Selected: ${state.selectedDateMillis}")
    }
}



/*
@OptIn(ExperimentalTime::class)
fun Long?.toFormattedDateToString () : String {

    val instant = Instant.fromEpochMilliseconds(this ?: System.currentTimeMillis())
    val date = instant.toLocalDateTime(TimeZone.currentSystemDefault()).date
    val formatter = LocalDate.Format {
        // 25/9/2025
        dayOfMonth(); char('/'); monthNumber(); char('/'); year()


        // Jan 02, 2025
//        monthName(MonthNames.ENGLISH_ABBREVIATED); char(' '); dayOfMonth(); char(','); year()
    }

    return formatter.format(date)
}

*/





/*
@OptIn(ExperimentalMaterial3Api::class)
object PresentOrFutureSelectableDates: SelectableDates {


    private val timeZone = TimeZone.currentSystemDefault()
    private val today = Clock.System.now().toLocalDateTime(timeZone).date


    override fun isSelectableDate(utcTimeMillis: Long): Boolean {
        val date = Instant.fromEpochMilliseconds(utcTimeMillis).toLocalDateTime(timeZone).date
        return date >= today
    }

    override fun isSelectableYear(year: Int): Boolean {
        return year >= today.year
    }

}

*/




@Composable
@Preview(showBackground = true)
fun LearnTopAppBarPrev(modifier: Modifier = Modifier) {

    LearnTopAppBar()
    CustomDatePicker()
    DatePicker()
}


@Composable
fun DatePicker(modifier: Modifier = Modifier) {

    var showDatePicker by remember { mutableStateOf(false)}



    Box(modifier = Modifier.fillMaxSize().padding(10.dp), contentAlignment = Alignment.Center){

        OutlinedTextField(value = "", onValueChange = {
        }, label = {
            Text("DD/MM/YYYY")
        }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(30.dp))
    }

}
