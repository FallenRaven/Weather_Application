The main files are WeatherRepository, WeatherAPIService, DetailScreen, HomeScreen and WeatherVM.

WeatherRepository fetches, stores and transform the data.

WeatherAPIService is used to fetch the data.

WeatherVM feeds the UI the necessary data and handles any requests from the UI

HomeScreen and DetailScreen is the UI


HomeScrren and DetailScreen is connected to WeatherVM which is connected to WeatherRepository which is connected to WeatherAPIService
