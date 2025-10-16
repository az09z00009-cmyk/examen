package orozco.omar.examen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import orozco.omar.examen.ui.theme.ExamenTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            pantalla1();
        }
    }
}




@Preview(showBackground = true)
@Composable
fun pantalla1(modifier: Modifier = Modifier) {


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp),
        //espacio entre cada item
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ){
        //espaciador para aplicacion movil
        Spacer(modifier = Modifier.height(10.dp))


            Text(
                text = "Onion Math",
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 25.sp,
                modifier = Modifier
                    .fillMaxWidth(), // abarca todo el ancho disponible
                textAlign = androidx
                    .compose
                    .ui.text.style.TextAlign.Center // centra el texto
               )


        //fila
        Row(   modifier = Modifier.fillMaxWidth()
            .height(50.dp), //tamaño de la fila
            // espacio entre campos
            horizontalArrangement = Arrangement.spacedBy(15.dp)
        ){

        Box(modifier = Modifier.fillMaxSize()
            .size(50.dp) // define el tamaño del círculo
            .clip(CircleShape) // recorta los bordes en forma de círculo
            .background(Color.Magenta) //aplicacion del background()
            .weight(1f),
            contentAlignment = Alignment.Center){

            Image(
                painter = painterResource(id = R.drawable.tobyfox), // usa el nombre del archivo sin extensión
                contentDescription = "Imagen de Toby Fox",
                modifier = Modifier.size(50.dp), // ajusta el tamaño de la imagen
                contentScale = ContentScale.Fit // mantiene proporciones sin recortar
            )
        }
            Column(   modifier = Modifier.fillMaxWidth().weight(2.5f), //abarca el espacio nesesario
                //espacio entre cada item
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ){

                Text(
                    //proporcion
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    text = "kizamiz",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 15.sp
                )

                Text(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    text = "Glade 4",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 13.sp
                )

            }

            Text(
                modifier = Modifier.fillMaxSize().weight(1f),
                text = "Glade",
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 20.sp
            )
        }

        Text(

            text = "Start",
            style = MaterialTheme.typography.headlineMedium,
            fontSize = 25.sp //tamaño del texto
        )

        Box(modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)// ajusta el tamaño a gusto
            .background(Color.Green),
            contentAlignment = Alignment.Center){

            Row(   modifier = Modifier.fillMaxWidth()
                .height(140.dp), //tamaño de la fila
                // espacio entre campos
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ){
                Text(
                    modifier = Modifier.fillMaxSize()
                        .weight(0.5f), //proporcion el en row
                    text = "Numbers",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 25.sp
                )

                Image(

                    painter = painterResource(id = R.drawable.tobyfox), // usa el nombre del archivo sin extensión
                    contentDescription = "Imagen de Toby Fox",
                    modifier = Modifier.size(150.dp), // ajusta el tamaño de la imagen
                    contentScale = ContentScale.Fit // mantiene proporciones sin recortar
                )
            }


        }

        Text(
            modifier = Modifier.fillMaxWidth()
                .height(50.dp), //tamaño del texto,
            text = "Courses",
            style = MaterialTheme.typography.headlineMedium,
            fontSize = 25.sp
        )

        Row(   modifier = Modifier.fillMaxWidth()
            .height(140.dp), //tamaño de la fila
            // espacio entre campos
            horizontalArrangement = Arrangement.spacedBy(15.dp)
        ){
            Box(modifier = Modifier
                .fillMaxSize()
                .weight(3.5f) //proporcion el en row
                .fillMaxWidth()
                .height(150.dp)// ajusta el tamaño del alto a gusto
                .background(Color.Cyan),
                contentAlignment = Alignment.Center){

                Image(

                    painter = painterResource(id = R.drawable.tobyfox), // usa el nombre del archivo sin extensión
                    contentDescription = "Imagen de Toby Fox",
                    modifier = Modifier.size(150.dp), // ajusta el tamaño de la imagen
                    contentScale = ContentScale.Fit // mantiene proporciones sin recortar
                )
            }

            Column(   modifier = Modifier.fillMaxWidth()
                .weight(2.5f), //proporcion en el row
                //espacio entre cada item
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ){

                Text(
                    //proporcion
                    modifier = Modifier.fillMaxWidth().weight(0.25f),
                    text = "Tri for 7 Days",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 15.sp, //tamaño del texto
                            textAlign = androidx
                            .compose
                            .ui.text.style.TextAlign.Left // ala izquierda
                )

                Text(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    text = "Start on Aug. 1st",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 13.sp,
                    textAlign = androidx
                        .compose
                        .ui.text.style.TextAlign.Start // al inicio
                )

            }

            Column(   modifier = Modifier.fillMaxWidth()
                .weight(2.5f), //proporcion en el row
                //espacio entre cada item
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ){

                Text(
                    //proporcion
                    modifier = Modifier.fillMaxWidth().weight(0.25f),
                    text = "Y9.9",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 20.sp, //tamaño del texto
                    textAlign = androidx
                        .compose
                        .ui.text.style.TextAlign.End // al final
                )

                Text(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    text = "Y9.8",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 13.sp,
                    textAlign = androidx
                        .compose
                        .ui.text.style.TextAlign.End // al final
                )

            }
        }

        Row(   modifier = Modifier.fillMaxWidth()
            .height(140.dp), //tamaño de la fila
            // espacio entre campos
            horizontalArrangement = Arrangement.spacedBy(15.dp)
        ){
            Box(modifier = Modifier
                .fillMaxSize()
                .weight(3.5f) //proporcion el en row
                .fillMaxWidth()
                .height(150.dp)// ajusta el tamaño del alto a gusto
                .background(Color.Magenta),
                contentAlignment = Alignment.Center){

                Image(

                    painter = painterResource(id = R.drawable.tobyfox), // usa el nombre del archivo sin extensión
                    contentDescription = "Imagen de Toby Fox",
                    modifier = Modifier.size(150.dp), // ajusta el tamaño de la imagen
                    contentScale = ContentScale.Fit // mantiene proporciones sin recortar
                )
            }

            Column(   modifier = Modifier.fillMaxWidth()
                .weight(2.5f), //proporcion en el row
                //espacio entre cada item
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ){

                Text(
                    //proporcion
                    modifier = Modifier.fillMaxWidth().weight(0.25f),
                    text = "Tri for 7 Days",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 15.sp, //tamaño del texto
                    textAlign = androidx
                        .compose
                        .ui.text.style.TextAlign.Left // ala izquierda
                )

                Text(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    text = "Start on Aug. 1st",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 13.sp,
                    textAlign = androidx
                        .compose
                        .ui.text.style.TextAlign.Start // al inicio
                )

            }

            Column(   modifier = Modifier.fillMaxWidth()
                .weight(2.5f), //proporcion en el row
                //espacio entre cada item
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ){

                Text(
                    //proporcion
                    modifier = Modifier.fillMaxWidth().weight(0.25f),
                    text = "Y9.9",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 20.sp, //tamaño del texto
                    textAlign = androidx
                        .compose
                        .ui.text.style.TextAlign.End // al final
                )

                Text(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    text = "Y9.8",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 13.sp,
                    textAlign = androidx
                        .compose
                        .ui.text.style.TextAlign.End // al final
                )

            }
        }

    }

}

@Preview(showBackground = true)
@Composable
fun pantalla2(modifier: Modifier = Modifier){

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp),
        //espacio entre cada item
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        //espaciador para aplicacion movil
        Spacer(modifier = Modifier.height(10.dp))


        Text(
            text = "Onion Math",
            style = MaterialTheme.typography.headlineMedium,
            fontSize = 25.sp,
            modifier = Modifier
                .fillMaxWidth(), // abarca todo el ancho disponible
            textAlign = androidx
                .compose
                .ui.text.style.TextAlign.Center // centra el texto
        )
        Box(modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)// ajusta el tamaño a gusto
            .size(10.dp) // define el tamaño del círculo
            .clip(CircleShape), // recorta los bordes en forma de círculo,
            contentAlignment = Alignment.Center){

            Image(
                painter = painterResource(id = R.drawable.tobyfox), // usa el nombre del archivo sin extensión
                contentDescription = "Imagen de Toby Fox",
                modifier = Modifier.size(150.dp)
                    .clip(CircleShape)
                    .background(Color.Magenta), // recorta los bordes en forma de círculo, // ajusta el tamaño de la imagen
                contentScale = ContentScale.Fit // mantiene proporciones sin recortar
            )
        }

        Text(
            text = "Kizamiz",
            style = MaterialTheme.typography.headlineMedium,
            fontSize = 17.sp,
            modifier = Modifier
                .fillMaxWidth(), // abarca todo el ancho disponible
            textAlign = androidx
                .compose
                .ui.text.style.TextAlign.Center // centra el texto
        )
        Text(
            text = "Grade 4",
            style = MaterialTheme.typography.headlineMedium,
            fontSize = 15.sp,
            modifier = Modifier
                .fillMaxWidth(), // abarca todo el ancho disponible
            textAlign = androidx
                .compose
                .ui.text.style.TextAlign.Center // centra el texto
        )

        Row(   modifier = Modifier.fillMaxWidth()
            .height(50.dp) //tamaño de la fila
            .background(Color.LightGray),
            // espacio entre campos
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ){
            Text(
                text = "Deadlain is coming!",
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 15.sp,
                modifier = Modifier
                    .fillMaxSize().weight(1f), // abarca
                textAlign = androidx
                    .compose
                    .ui.text.style.TextAlign.Start // centra el texto
            )

            Text(
                text = ">  ",
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 25.sp,
                modifier = Modifier
                    .fillMaxSize().weight(1f), // abarca
                textAlign = androidx
                    .compose
                    .ui.text.style.TextAlign.End// centra el texto
            )



        }

        Text(
            text = "Learning",
            style = MaterialTheme.typography.headlineMedium,
            fontSize = 25.sp,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),// ajusta el tamaño a gusto
            textAlign = androidx
                .compose
                .ui.text.style.TextAlign.Start // centra el texto
        )

        Box(modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)// ajusta el tamaño a gusto
            .background(Color.Green),
            contentAlignment = Alignment.Center){

            Row(   modifier = Modifier.fillMaxWidth()
                .height(140.dp), //tamaño de la fila
                // espacio entre campos
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ){
                Text(
                    modifier = Modifier.fillMaxSize()
                        .weight(0.5f), //proporcion el en row
                    text = "Numbers",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 25.sp
                )

                Image(

                    painter = painterResource(id = R.drawable.tobyfox), // usa el nombre del archivo sin extensión
                    contentDescription = "Imagen de Toby Fox",
                    modifier = Modifier.size(150.dp), // ajusta el tamaño de la imagen
                    contentScale = ContentScale.Fit // mantiene proporciones sin recortar
                )
            }


        }

        //espaciador para aplicacion movil
        Spacer(modifier = Modifier.height(10.dp))

        Box(modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)// ajusta el tamaño a gusto
            .background(Color.Green),
            contentAlignment = Alignment.Center){

            Row(   modifier = Modifier.fillMaxWidth()
                .height(140.dp), //tamaño de la fila
                // espacio entre campos
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ){
                Text(
                    modifier = Modifier.fillMaxSize()
                        .weight(0.5f), //proporcion el en row
                    text = "Numbers",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 25.sp
                )

                Image(

                    painter = painterResource(id = R.drawable.tobyfox), // usa el nombre del archivo sin extensión
                    contentDescription = "Imagen de Toby Fox",
                    modifier = Modifier.size(150.dp), // ajusta el tamaño de la imagen
                    contentScale = ContentScale.Fit // mantiene proporciones sin recortar
                )
            }


        }



    }
}