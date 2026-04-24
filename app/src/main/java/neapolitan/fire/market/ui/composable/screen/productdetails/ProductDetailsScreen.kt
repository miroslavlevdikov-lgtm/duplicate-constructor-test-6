package neapolitan.fire.market.ui.composable.screen.productdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import neapolitan.fire.market.R
import neapolitan.fire.market.data.model.Product
import neapolitan.fire.market.ui.composable.shared.NPLFRContentWrapper
import neapolitan.fire.market.ui.composable.shared.NPLFREmptyView
import neapolitan.fire.market.ui.state.DataUiState
import neapolitan.fire.market.ui.theme.BackgroundCream
import neapolitan.fire.market.ui.theme.BorderWarm
import neapolitan.fire.market.ui.theme.MutedWarm
import neapolitan.fire.market.ui.theme.RichBrown
import neapolitan.fire.market.ui.theme.SurfaceWhite
import neapolitan.fire.market.ui.theme.Terracotta
import neapolitan.fire.market.ui.viewmodel.ProductDetailsViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProductDetailsScreen(
    productId: Int,
    modifier: Modifier = Modifier,
    viewModel: ProductDetailsViewModel = koinViewModel(),
) {
    val productState by viewModel.productDetailsState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.observeProductDetails(productId)
    }

    ProductDetailsScreenContent(
        productState = productState,
        modifier = modifier,
        onAddToCart = viewModel::addProductToCart,
    )
}

@Composable
private fun ProductDetailsScreenContent(
    productState: DataUiState<Product>,
    modifier: Modifier = Modifier,
    onAddToCart: () -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundCream),
    ) {
        NPLFRContentWrapper(
            dataState = productState,
            modifier = Modifier.weight(1f),

            dataPopulated = {
                val data = (productState as DataUiState.Populated).data
                ProductDetailsPopulated(
                    product = data,
                    onAddToCart = onAddToCart,
                )
            },

            dataEmpty = {
                NPLFREmptyView(
                    primaryText = stringResource(R.string.product_details_state_empty_primary_text),
                    modifier = Modifier.fillMaxSize(),
                )
            },
        )
    }
}

@Composable
private fun ProductDetailsPopulated(
    product: Product,
    onAddToCart: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
    ) {
        AsyncImage(
            model = product.imageUrl,
            contentDescription = stringResource(R.string.product_image_description),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
        ) {
            SuggestionChip(
                onClick = {},
                enabled = false,
                label = {
                    Text(
                        text = stringResource(product.category.titleRes),
                        fontSize = 12.sp,
                        color = Terracotta,
                    )
                },
                colors = SuggestionChipDefaults.suggestionChipColors(
                    containerColor = SurfaceWhite,
                    disabledContainerColor = SurfaceWhite,
                    disabledLabelColor = Terracotta
                ),
                border = SuggestionChipDefaults.suggestionChipBorder(
                    enabled = false,
                    disabledBorderColor = BorderWarm
                ),
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = product.title,
                color = RichBrown,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Normal,
                fontSize = 26.sp,
                lineHeight = 32.sp,
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "£%.2f".format(product.price),
                color = Terracotta,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = product.description,
                color = MutedWarm,
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 26.sp,
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onAddToCart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Terracotta,
                    contentColor = SurfaceWhite,
                ),
            ) {
                Text(
                    text = stringResource(R.string.button_add_to_cart_label).uppercase(),
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 1.sp,
                    fontSize = 15.sp,
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
