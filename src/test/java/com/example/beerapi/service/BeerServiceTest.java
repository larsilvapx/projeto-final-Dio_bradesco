package com.example.beerapi.service;
import org.junit.jupiter.api.*; import org.mockito.*; import com.example.beerapi.dto.*;
import com.example.beerapi.entity.*; import com.example.beerapi.mapper.*; import com.example.beerapi.repository.*;
import java.util.*; import static org.mockito.Mockito.*; import static org.hamcrest.MatcherAssert.*; import static org.hamcrest.Matchers.*;
class BeerServiceTest{
 @Mock BeerRepository repo; @InjectMocks BeerService service;
 BeerMapper mapper = BeerMapper.INSTANCE;
 @BeforeEach void setup(){ MockitoAnnotations.openMocks(this); }
 @Test void createBeerTest() throws Exception{
  BeerDTO dto = BeerDTO.builder().name("Skol").brand("Ambev").max(50).quantity(10).build();
  when(repo.findByName("Skol")).thenReturn(Optional.empty());
  Beer b = mapper.toModel(dto); b.setId(1L);
  when(repo.save(any())).thenReturn(b);
  BeerDTO out = service.createBeer(dto);
  assertThat(out.getName(),is("Skol"));
 }
}