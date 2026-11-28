package com.hathway.littlesprout.presentation.common_components

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hathway.littlesprout.domain.model.AppSettings
import com.hathway.littlesprout.domain.repository.ProgressRepository
import com.hathway.littlesprout.domain.repository.SettingsRepository
import com.hathway.littlesprout.presentation.music.getAudioPlayer
import com.hathway.littlesprout.presentation.util.CategoryConstants
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import littlesprout.shared.generated.resources.*

class CommonViewModel(
    private val progressRepository: ProgressRepository? = null,
    private val settingsRepository: SettingsRepository? = null,
    injectedAudioPlayer: com.hathway.littlesprout.presentation.music.AudioPlayer? = null
) : ViewModel() {

    private val _birdList = MutableStateFlow(
        listOf(
            CommonItem(
                letter = "1",
                letterImage = Res.drawable.bird_hornbill,
                objectImage = Res.drawable.bird_hornbill,
                description = "Hornbill",
                audio = "audio_hornbill.mp3"
            ), CommonItem(
                letter = "2",
                letterImage = Res.drawable.bird_crow,
                objectImage = Res.drawable.bird_crow,
                description = "Crow",
                audio = "audio_crow.mp3"
            ), CommonItem(
                letter = "3",
                letterImage = Res.drawable.bird_parrot,
                objectImage = Res.drawable.bird_parrot,
                description = "Parrot",
                audio = "audio_parrot.mp3"
            ), CommonItem(
                letter = "4",
                letterImage = Res.drawable.bird_Flamingo,
                objectImage = Res.drawable.bird_Flamingo,
                description = "Flamingo",
                audio = "audio_flamingo.mp3"
            ), CommonItem(
                letter = "5",
                letterImage = Res.drawable.bird_Woodpecker,
                objectImage = Res.drawable.bird_Woodpecker,
                description = "Woodpecker",
                audio = "audio_woodpecker.mp3"
            ), CommonItem(
                letter = "6",
                letterImage = Res.drawable.bird_Kingfisher,
                objectImage = Res.drawable.bird_Kingfisher,
                description = "Kingfisher",
                audio = "audio_kingfisher.mp3"
            ), CommonItem(
                letter = "7",
                letterImage = Res.drawable.bird_Hen,
                objectImage = Res.drawable.bird_Hen,
                description = "Hen",
                audio = "audio_hen.mp3"
            ), CommonItem(
                letter = "8",
                letterImage = Res.drawable.bird_duck,
                objectImage = Res.drawable.bird_duck,
                description = "Duck",
                audio = "audio_duck.mp3"
            ), CommonItem(
                letter = "9",
                letterImage = Res.drawable.bird_Peacock,
                objectImage = Res.drawable.bird_Peacock,
                description = "Peacock",
                audio = "audio_peacock.mp3"
            ), CommonItem(
                letter = "10",
                letterImage = Res.drawable.bird_owl,
                objectImage = Res.drawable.bird_owl,
                description = "Owl",
                audio = "audio_owl.mp3"
            ), CommonItem(
                letter = "11",
                letterImage = Res.drawable.bird_Penguin,
                objectImage = Res.drawable.bird_Penguin,
                description = "Penguin",
                audio = "audio_penguin.mp3"
            ), CommonItem(
                letter = "12",
                letterImage = Res.drawable.bird_Rooster,
                objectImage = Res.drawable.bird_Rooster,
                description = "Rooster",
                audio = "audio_rooster.mp3"
            ), CommonItem(
                letter = "13",
                letterImage = Res.drawable.bird_Seagull,
                objectImage = Res.drawable.bird_Seagull,
                description = "Seagull",
                audio = "audio_seagull.mp3"
            ), CommonItem(
                letter = "14",
                letterImage = Res.drawable.bird_Eagle,
                objectImage = Res.drawable.bird_Eagle,
                description = "Eagle",
                audio = "audio_eagle.mp3"
            ), CommonItem(
                letter = "15",
                letterImage = Res.drawable.bird_Macaw,
                objectImage = Res.drawable.bird_Macaw,
                description = "Macaw",
                audio = "audio_macaw.mp3"
            ), CommonItem(
                letter = "16",
                letterImage = Res.drawable.bird_Ostrich,
                objectImage = Res.drawable.bird_Ostrich,
                description = "Ostrich",
                audio = "audio_ostrich.mp3"
            ), CommonItem(
                letter = "17",
                letterImage = Res.drawable.bird_Sparrow,
                objectImage = Res.drawable.bird_Sparrow,
                description = "Sparrow",
                audio = "audio_sparrow.mp3"
            ), CommonItem(
                letter = "18",
                letterImage = Res.drawable.icon_bird_pigeon,
                objectImage = Res.drawable.icon_bird_pigeon,
                description = "Pigeon",
                audio = "audio_pigeon.mp3"
            ), CommonItem(
                letter = "19",
                letterImage = Res.drawable.icon_bird_swan,
                objectImage = Res.drawable.icon_bird_swan,
                description = "Swan",
                audio = "audio_swan.mp3"
            ), CommonItem(
                letter = "20",
                letterImage = Res.drawable.icon_bird_hummingbird,
                objectImage = Res.drawable.icon_bird_hummingbird,
                description = "Hummingbird",
                audio = "audio_hummingbird.mp3"
            ), CommonItem(
                letter = "21",
                letterImage = Res.drawable.icon_bird_toucan,
                objectImage = Res.drawable.icon_bird_toucan,
                description = "Toucan",
                audio = "audio_toucan.mp3"
            ), CommonItem(
                letter = "22",
                letterImage = Res.drawable.icon_bird_pelican,
                objectImage = Res.drawable.icon_bird_pelican,
                description = "Pelican",
                audio = "audio_pelican.mp3"
            ), CommonItem(
                letter = "23",
                letterImage = Res.drawable.icon_bird_hawk,
                objectImage = Res.drawable.icon_bird_hawk,
                description = "Hawk",
                audio = "audio_hawk.mp3"
            ), CommonItem(
                letter = "24",
                letterImage = Res.drawable.icon_bird_falcon,
                objectImage = Res.drawable.icon_bird_falcon,
                description = "Falcon",
                audio = "audio_falcon.mp3"
            ), CommonItem(
                letter = "25",
                letterImage = Res.drawable.icon_bird_vulture,
                objectImage = Res.drawable.icon_bird_vulture,
                description = "Vulture",
                audio = "audio_vulture.mp3"
            ), CommonItem(
                letter = "26",
                letterImage = Res.drawable.icon_bird_stork,
                objectImage = Res.drawable.icon_bird_stork,
                description = "Stork",
                audio = "audio_stork.mp3"
            ), CommonItem(
                letter = "27",
                letterImage = Res.drawable.icon_bird_crane,
                objectImage = Res.drawable.icon_bird_crane,
                description = "Crane",
                audio = "audio_crane.mp3"
            ), CommonItem(
                letter = "28",
                letterImage = Res.drawable.icon_bird_heron,
                objectImage = Res.drawable.icon_bird_heron,
                description = "Heron",
                audio = "audio_heron.mp3"
            ), CommonItem(
                letter = "29",
                letterImage = Res.drawable.icon_bird_kiwi,
                objectImage = Res.drawable.icon_bird_kiwi,
                description = "Kiwi",
                audio = "audio_kiwi.mp3"
            ), CommonItem(
                letter = "30",
                letterImage = Res.drawable.icon_bird_turkey,
                objectImage = Res.drawable.icon_bird_turkey,
                description = "Turkey",
                audio = "audio_turkey.mp3"
            ), CommonItem(
                letter = "31",
                letterImage = Res.drawable.icon_bird_goose,
                objectImage = Res.drawable.icon_bird_goose,
                description = "Goose",
                audio = "audio_goose.mp3"
            ), CommonItem(
                letter = "32",
                letterImage = Res.drawable.icon_bird_robin,
                objectImage = Res.drawable.icon_bird_robin,
                description = "Robin",
                audio = "audio_robin.mp3"
            ), CommonItem(
                letter = "33",
                letterImage = Res.drawable.icon_bird_bluejay,
                objectImage = Res.drawable.icon_bird_bluejay,
                description = "Blue Jay",
                audio = "audio_bluejay.mp3"
            ), CommonItem(
                letter = "34",
                letterImage = Res.drawable.icon_bird_cardinal,
                objectImage = Res.drawable.icon_bird_cardinal,
                description = "Cardinal",
                audio = "audio_cardinal.mp3"
            ), CommonItem(
                letter = "35",
                letterImage = Res.drawable.icon_bird_canary,
                objectImage = Res.drawable.icon_bird_canary,
                description = "Canary",
                audio = "audio_canary.mp3"
            ), CommonItem(
                letter = "36",
                letterImage = Res.drawable.icon_bird_cockatoo,
                objectImage = Res.drawable.icon_bird_cockatoo,
                description = "Cockatoo",
                audio = "audio_cockatoo.mp3"
            ), CommonItem(
                letter = "37",
                letterImage = Res.drawable.icon_bird_emu,
                objectImage = Res.drawable.icon_bird_emu,
                description = "Emu",
                audio = "audio_emu.mp3"
            ), CommonItem(
                letter = "38",
                letterImage = Res.drawable.icon_bird_swallow,
                objectImage = Res.drawable.icon_bird_swallow,
                description = "Swallow",
                audio = "audio_swallow.mp3"
            ), CommonItem(
                letter = "39",
                letterImage = Res.drawable.icon_bird_dove,
                objectImage = Res.drawable.icon_bird_dove,
                description = "Dove",
                audio = "audio_dove.mp3"
            ), CommonItem(
                letter = "40",
                letterImage = Res.drawable.icon_bird_puffin,
                objectImage = Res.drawable.icon_bird_puffin,
                description = "Puffin",
                audio = "audio_puffin.mp3"
            )
        )
    )

    private val _fruitsList = MutableStateFlow(
        listOf(
            CommonItem(
                letter = "1",
                letterImage = Res.drawable.img_apple,
                objectImage = Res.drawable.img_apple,
                description = "Apple",
                audio = "audio_apple.mp3"
            ), CommonItem(
                letter = "2",
                letterImage = Res.drawable.fruits_Banana,
                objectImage = Res.drawable.fruits_Banana,
                description = "Banana",
                audio = "audio_banana.mp3"
            ), CommonItem(
                letter = "3",
                letterImage = Res.drawable.fruit_Watermelon,
                objectImage = Res.drawable.fruit_Watermelon,
                description = "Watermelon",
                audio = "audio_watermelon.mp3"
            ), CommonItem(
                letter = "4",
                letterImage = Res.drawable.fruit_Pineapple,
                objectImage = Res.drawable.fruit_Pineapple,
                description = "Pineapple",
                audio = "audio_pineapple.mp3"
            ), CommonItem(
                letter = "5",
                letterImage = Res.drawable.fruit_kiwi,
                objectImage = Res.drawable.fruit_kiwi,
                description = "Kiwi",
                audio = "audio_kiwi.mp3"
            ), CommonItem(
                letter = "7",
                letterImage = Res.drawable.fruit_Oranges,
                objectImage = Res.drawable.fruit_Oranges,
                description = "Orange",
                audio = "audio_orange.mp3"
            ), CommonItem(
                letter = "8",
                letterImage = Res.drawable.fruit_Strawberry,
                objectImage = Res.drawable.fruit_Strawberry,
                description = "Strawberry",
                audio = "audio_strawberry.mp3"
            ), CommonItem(
                letter = "9",
                letterImage = Res.drawable.fruit_Dragon,
                objectImage = Res.drawable.fruit_Dragon,
                description = "Dragon Fruit",
                audio = "audio_dragon_fruit.mp3"
            ), CommonItem(
                letter = "10",
                letterImage = Res.drawable.fruit_Limes,
                objectImage = Res.drawable.fruit_Limes,
                description = "Limes",
                audio = "audio_limes.mp3"
            ), CommonItem(
                letter = "11",
                letterImage = Res.drawable.fruit_Cherry,
                objectImage = Res.drawable.fruit_Cherry,
                description = "Cherry",
                audio = "audio_cherry.mp3"
            ), CommonItem(
                letter = "12",
                letterImage = Res.drawable.fruit_Peach,
                objectImage = Res.drawable.fruit_Peach,
                description = "Peach",
                audio = "audio_peach.mp3"
            ), CommonItem(
                letter = "13",
                letterImage = Res.drawable.fruit_Citrus,
                objectImage = Res.drawable.fruit_Citrus,
                description = "Citrus",
                audio = "audio_citrus.mp3"
            ), CommonItem(
                letter = "14",
                letterImage = Res.drawable.fruit_Grapes,
                objectImage = Res.drawable.fruit_Grapes,
                description = "Grapes",
                audio = "audio_grapes.mp3"
            )/*, CommonItem(
                letter = "15",
                letterImage = Res.drawable.fruit_Mango,
                objectImage = Res.drawable.fruit_Mango,
                description = "Mango",
                audio = "audio_mango.mp3"
            ), CommonItem(
                letter = "16",
                letterImage = Res.drawable.fruit_Papaya,
                objectImage = Res.drawable.fruit_Papaya,
                description = "Papaya",
                audio = "audio_papaya.mp3"
            ), CommonItem(
                letter = "17",
                letterImage = Res.drawable.fruit_Pear,
                objectImage = Res.drawable.fruit_Pear,
                description = "Pear",
                audio = "audio_pear.mp3"
            ), CommonItem(
                letter = "18",
                letterImage = Res.drawable.fruit_Blueberry,
                objectImage = Res.drawable.fruit_Blueberry,
                description = "Blueberry",
                audio = "audio_blueberry.mp3"
            ), CommonItem(
                letter = "19",
                letterImage = Res.drawable.fruit_Raspberry,
                objectImage = Res.drawable.fruit_Raspberry,
                description = "Raspberry",
                audio = "audio_raspberry.mp3"
            ), CommonItem(
                letter = "20",
                letterImage = Res.drawable.fruit_Blackberry,
                objectImage = Res.drawable.fruit_Blackberry,
                description = "Blackberry",
                audio = "audio_blackberry.mp3"
            ), CommonItem(
                letter = "21",
                letterImage = Res.drawable.fruit_Pomegranate,
                objectImage = Res.drawable.fruit_Pomegranate,
                description = "Pomegranate",
                audio = "audio_pomegranate.mp3"
            ), CommonItem(
                letter = "22",
                letterImage = Res.drawable.fruit_Guava,
                objectImage = Res.drawable.fruit_Guava,
                description = "Guava",
                audio = "audio_guava.mp3"
            ), CommonItem(
                letter = "23",
                letterImage = Res.drawable.fruit_Lychee,
                objectImage = Res.drawable.fruit_Lychee,
                description = "Lychee",
                audio = "audio_lychee.mp3"
            ), CommonItem(
                letter = "24",
                letterImage = Res.drawable.fruit_Coconut,
                objectImage = Res.drawable.fruit_Coconut,
                description = "Coconut",
                audio = "audio_coconut.mp3"
            ), CommonItem(
                letter = "25",
                letterImage = Res.drawable.fruit_Avocado,
                objectImage = Res.drawable.fruit_Avocado,
                description = "Avocado",
                audio = "audio_avocado.mp3"
            ), CommonItem(
                letter = "26",
                letterImage = Res.drawable.fruit_Lemon,
                objectImage = Res.drawable.fruit_Lemon,
                description = "Lemon",
                audio = "audio_lemon.mp3"
            ), CommonItem(
                letter = "27",
                letterImage = Res.drawable.fruit_Plum,
                objectImage = Res.drawable.fruit_Plum,
                description = "Plum",
                audio = "audio_plum.mp3"
            ), CommonItem(
                letter = "28",
                letterImage = Res.drawable.fruit_Apricot,
                objectImage = Res.drawable.fruit_Apricot,
                description = "Apricot",
                audio = "audio_apricot.mp3"
            ), CommonItem(
                letter = "29",
                letterImage = Res.drawable.fruit_Fig,
                objectImage = Res.drawable.fruit_Fig,
                description = "Fig",
                audio = "audio_fig.mp3"
            ), CommonItem(
                letter = "30",
                letterImage = Res.drawable.fruit_Jackfruit,
                objectImage = Res.drawable.fruit_Jackfruit,
                description = "Jackfruit",
                audio = "audio_jackfruit.mp3"
            ), CommonItem(
                letter = "31",
                letterImage = Res.drawable.fruit_Durian,
                objectImage = Res.drawable.fruit_Durian,
                description = "Durian",
                audio = "audio_durian.mp3"
            ), CommonItem(
                letter = "32",
                letterImage = Res.drawable.fruit_Mangosteen,
                objectImage = Res.drawable.fruit_Mangosteen,
                description = "Mangosteen",
                audio = "audio_mangosteen.mp3"
            ), CommonItem(
                letter = "33",
                letterImage = Res.drawable.fruit_Rambutan,
                objectImage = Res.drawable.fruit_Rambutan,
                description = "Rambutan",
                audio = "audio_rambutan.mp3"
            ), CommonItem(
                letter = "34",
                letterImage = Res.drawable.fruit_Starfruit,
                objectImage = Res.drawable.fruit_Starfruit,
                description = "Starfruit",
                audio = "audio_starfruit.mp3"
            ), CommonItem(
                letter = "35",
                letterImage = Res.drawable.fruit_Passionfruit,
                objectImage = Res.drawable.fruit_Passionfruit,
                description = "Passion Fruit",
                audio = "audio_passion_fruit.mp3"
            )*/
        )
    )

    private val _bodyPartsList = MutableStateFlow(
        listOf(
            CommonItem(
                letter = "1",
                letterImage = Res.drawable.icon_head,
                objectImage = Res.drawable.icon_head,
                description = "Head",
                audio = "audio_head.mp3"
            ),
            CommonItem(
                letter = "2",
                letterImage = Res.drawable.icon_hair,
                objectImage = Res.drawable.icon_hair,
                description = "Hair",
                audio = "audio_hair.mp3"
            ),
            CommonItem(
                letter = "3",
                letterImage = Res.drawable.icon_face,
                objectImage = Res.drawable.icon_face,
                description = "Face",
                audio = "audio_face.mp3"
            ),
            CommonItem(
                letter = "4",
                letterImage = Res.drawable.icon_forehead,
                objectImage = Res.drawable.icon_forehead,
                description = "Forehead",
                audio = "audio_forehead.mp3"
            ),
            CommonItem(
                letter = "5",
                letterImage = Res.drawable.icon_eyebrow,
                objectImage = Res.drawable.icon_eyebrow,
                description = "Eyebrow",
                audio = "audio_eyebrow.mp3"
            )
        )
    )

    private val _professionalsList = MutableStateFlow(
        listOf(
            CommonItem(
                letter = "1",
                letterImage = Res.drawable.icon_doctor,
                objectImage = Res.drawable.icon_doctor,
                description = "Doctor",
                audio = "audio_doctor.mp3"
            ),
            CommonItem(
                letter = "2",
                letterImage = Res.drawable.icon_engineer,
                objectImage = Res.drawable.icon_engineer,
                description = "Engineer",
                audio = "audio_engineer.mp3"
            ),
            CommonItem(
                letter = "3",
                letterImage = Res.drawable.icon_teacher,
                objectImage = Res.drawable.icon_teacher,
                description = "Teacher",
                audio = "audio_teacher.mp3"
            ),
            CommonItem(
                letter = "4",
                letterImage = Res.drawable.icon_police,
                objectImage = Res.drawable.icon_police,
                description = "Police",
                audio = "audio_police.mp3"
            ),
            CommonItem(
                letter = "5",
                letterImage = Res.drawable.icon_firefighter,
                objectImage = Res.drawable.icon_firefighter,
                description = "Firefighter",
                audio = "audio_firefighter.mp3"
            )
        )
    )

    private val _dinosaursList = MutableStateFlow(
        listOf(
            CommonItem(
                letter = "1",
                letterImage = Res.drawable.icon_tyrannosaurus,
                objectImage = Res.drawable.icon_tyrannosaurus,
                description = "Tyrannosaurus",
                audio = "audio_tyrannosaurus.mp3"
            ),
            CommonItem(
                letter = "2",
                letterImage = Res.drawable.icon_triceratops,
                objectImage = Res.drawable.icon_triceratops,
                description = "Triceratops",
                audio = "audio_triceratops.mp3"
            ),
            CommonItem(
                letter = "3",
                letterImage = Res.drawable.icon_stegosaurus,
                objectImage = Res.drawable.icon_stegosaurus,
                description = "Stegosaurus",
                audio = "audio_stegosaurus.mp3"
            ),
            CommonItem(
                letter = "4",
                letterImage = Res.drawable.icon_velociraptor,
                objectImage = Res.drawable.icon_velociraptor,
                description = "Velociraptor",
                audio = "audio_velociraptor.mp3"
            ),
            CommonItem(
                letter = "5",
                letterImage = Res.drawable.icon_brachiosaurus,
                objectImage = Res.drawable.icon_brachiosaurus,
                description = "Brachiosaurus",
                audio = "audio_brachiosaurus.mp3"
            )
        )
    )



    private val _vehiclesList = MutableStateFlow(
        listOf(
            CommonItem(
                letter = "1",
                letterImage = Res.drawable.vehicle_airplane,
                objectImage = Res.drawable.vehicle_airplane,
                description = "Airplane",
                audio = "audio_airplane.mp3"
            ), CommonItem(
                letter = "2",
                letterImage = Res.drawable.vehicle_ambulance,
                objectImage = Res.drawable.vehicle_ambulance,
                description = "Ambulance",
                audio = "audio_ambulance.mp3"
            ), CommonItem(
                letter = "3",
                letterImage = Res.drawable.vehicle_autorickshaw,
                objectImage = Res.drawable.vehicle_autorickshaw,
                description = "Autorickshaw",
                audio = "audio_autorickshaw.mp3"
            ), CommonItem(
                letter = "4",
                letterImage = Res.drawable.vehicle_bicycle,
                objectImage = Res.drawable.vehicle_bicycle,
                description = "Bicycle",
                audio = "audio_bicycle.mp3"
            ), CommonItem(
                letter = "5",
                letterImage = Res.drawable.vehicle_boat,
                objectImage = Res.drawable.vehicle_boat,
                description = "Boat",
                audio = "audio_boat.mp3"
            ), CommonItem(
                letter = "6",
                letterImage = Res.drawable.vehicle_bullock_cart,
                objectImage = Res.drawable.vehicle_bullock_cart,
                description = "Bullock cart",
                audio = "audio_bullock_cart.mp3"
            ), CommonItem(
                letter = "7",
                letterImage = Res.drawable.vehicle_bus,
                objectImage = Res.drawable.vehicle_bus,
                description = "Bus",
                audio = "audio_bus.mp3"
            ), CommonItem(
                letter = "8",
                letterImage = Res.drawable.vehicle_car,
                objectImage = Res.drawable.vehicle_car,
                description = "Car",
                audio = "audio_car.mp3"
            ), CommonItem(
                letter = "9",
                letterImage = Res.drawable.vehicle_fire_Truck,
                objectImage = Res.drawable.vehicle_fire_Truck,
                description = "Fire Truck",
                audio = "audio_fire_truck.mp3"
            ), CommonItem(
                letter = "10",
                letterImage = Res.drawable.vehicle_Helicopter,
                objectImage = Res.drawable.vehicle_Helicopter,
                description = "Helicopter",
                audio = "audio_helicopter.mp3"
            ), CommonItem(
                letter = "11",
                letterImage = Res.drawable.vehicle_jeep,
                objectImage = Res.drawable.vehicle_jeep,
                description = "Jeep",
                audio = "audio_jeep.mp3"
            ), CommonItem(
                letter = "12",
                letterImage = Res.drawable.vehicle_motor_bike,
                objectImage = Res.drawable.vehicle_motor_bike,
                description = "Motor Bike",
                audio = "audio_motor_bike.mp3"
            ), CommonItem(
                letter = "13",
                letterImage = Res.drawable.vehicle_scooter,
                objectImage = Res.drawable.vehicle_scooter,
                description = "Scooter",
                audio = "audio_scooter.mp3"
            ), CommonItem(
                letter = "14",
                letterImage = Res.drawable.vehicle_ship,
                objectImage = Res.drawable.vehicle_ship,
                description = "Ship",
                audio = "audio_ship.mp3"
            ), CommonItem(
                letter = "15",
                letterImage = Res.drawable.vehicle_Tractor,
                objectImage = Res.drawable.vehicle_Tractor,
                description = "Tractor",
                audio = "audio_tractor.mp3"
            ), CommonItem(
                letter = "16",
                letterImage = Res.drawable.vehicle_Train,
                objectImage = Res.drawable.vehicle_Train,
                description = "Train",
                audio = "audio_train.mp3"
            ), CommonItem(
                letter = "17",
                letterImage = Res.drawable.vehicle_Tram,
                objectImage = Res.drawable.vehicle_Tram,
                description = "Tram",
                audio = "audio_tram.mp3"
            ), CommonItem(
                letter = "18",
                letterImage = Res.drawable.vehicle_Truck,
                objectImage = Res.drawable.vehicle_Truck,
                description = "Truck",
                audio = "audio_truck.mp3"
            ), CommonItem(
                letter = "19",
                letterImage = Res.drawable.vehicle_Van,
                objectImage = Res.drawable.vehicle_Van,
                description = "Van",
                audio = "audio_van.mp3"
            ), CommonItem(
                letter = "20",
                letterImage = Res.drawable.vehicle_yacht,
                objectImage = Res.drawable.vehicle_yacht,
                description = "Yacht",
                audio = "audio_yacht.mp3"
            ), CommonItem(
                letter = "21",
                letterImage = Res.drawable.icon_vehicle_police_car,
                objectImage = Res.drawable.icon_vehicle_police_car,
                description = "Police Car",
                audio = "audio_police_car.mp3"
            ), CommonItem(
                letter = "22",
                letterImage = Res.drawable.icon_vehicle_taxi,
                objectImage = Res.drawable.icon_vehicle_taxi,
                description = "Taxi",
                audio = "audio_taxi.mp3"
            ), CommonItem(
                letter = "23",
                letterImage = Res.drawable.icon_vehicle_school_bus,
                objectImage = Res.drawable.icon_vehicle_school_bus,
                description = "School Bus",
                audio = "audio_school_bus.mp3"
            ), CommonItem(
                letter = "24",
                letterImage = Res.drawable.icon_vehicle_rocket,
                objectImage = Res.drawable.icon_vehicle_rocket,
                description = "Rocket",
                audio = "audio_rocket.mp3"
            ), CommonItem(
                letter = "25",
                letterImage = Res.drawable.icon_vehicle_submarine,
                objectImage = Res.drawable.icon_vehicle_submarine,
                description = "Submarine",
                audio = "audio_submarine.mp3"
            ), CommonItem(
                letter = "26",
                letterImage = Res.drawable.icon_vehicle_hot_air_balloon,
                objectImage = Res.drawable.icon_vehicle_hot_air_balloon,
                description = "Hot Air Balloon",
                audio = "audio_hot_air_balloon.mp3"
            ), CommonItem(
                letter = "27",
                letterImage = Res.drawable.icon_vehicle_excavator,
                objectImage = Res.drawable.icon_vehicle_excavator,
                description = "Excavator",
                audio = "audio_excavator.mp3"
            ), CommonItem(
                letter = "28",
                letterImage = Res.drawable.icon_vehicle_bulldozer,
                objectImage = Res.drawable.icon_vehicle_bulldozer,
                description = "Bulldozer",
                audio = "audio_bulldozer.mp3"
            ), CommonItem(
                letter = "29",
                letterImage = Res.drawable.icon_vehicle_crane,
                objectImage = Res.drawable.icon_vehicle_crane,
                description = "Crane",
                audio = "audio_crane.mp3"
            ), CommonItem(
                letter = "30",
                letterImage = Res.drawable.icon_vehicle_dump_truck,
                objectImage = Res.drawable.icon_vehicle_dump_truck,
                description = "Dump Truck",
                audio = "audio_dump_truck.mp3"
            ), CommonItem(
                letter = "31",
                letterImage = Res.drawable.icon_vehicle_cement_mixer,
                objectImage = Res.drawable.icon_vehicle_cement_mixer,
                description = "Cement Mixer",
                audio = "audio_cement_mixer.mp3"
            ), CommonItem(
                letter = "32",
                letterImage = Res.drawable.icon_vehicle_forklift,
                objectImage = Res.drawable.icon_vehicle_forklift,
                description = "Forklift",
                audio = "audio_forklift.mp3"
            ), CommonItem(
                letter = "33",
                letterImage = Res.drawable.icon_vehicle_garbage_truck,
                objectImage = Res.drawable.icon_vehicle_garbage_truck,
                description = "Garbage Truck",
                audio = "audio_garbage_truck.mp3"
            ), CommonItem(
                letter = "34",
                letterImage = Res.drawable.icon_vehicle_tow_truck,
                objectImage = Res.drawable.icon_vehicle_tow_truck,
                description = "Tow Truck",
                audio = "audio_tow_truck.mp3"
            ), CommonItem(
                letter = "35",
                letterImage = Res.drawable.icon_vehicle_ferry,
                objectImage = Res.drawable.icon_vehicle_ferry,
                description = "Ferry",
                audio = "audio_ferry.mp3"
            ), CommonItem(
                letter = "36",
                letterImage = Res.drawable.icon_vehicle_sailboat,
                objectImage = Res.drawable.icon_vehicle_sailboat,
                description = "Sailboat",
                audio = "audio_sailboat.mp3"
            ), CommonItem(
                letter = "37",
                letterImage = Res.drawable.icon_vehicle_canoe,
                objectImage = Res.drawable.icon_vehicle_canoe,
                description = "Canoe",
                audio = "audio_canoe.mp3"
            ), CommonItem(
                letter = "38",
                letterImage = Res.drawable.icon_vehicle_jetski,
                objectImage = Res.drawable.icon_vehicle_jetski,
                description = "Jet Ski",
                audio = "audio_jetski.mp3"
            ), CommonItem(
                letter = "39",
                letterImage = Res.drawable.icon_vehicle_metro,
                objectImage = Res.drawable.icon_vehicle_metro,
                description = "Metro",
                audio = "audio_metro.mp3"
            ), CommonItem(
                letter = "40",
                letterImage = Res.drawable.icon_vehicle_cable_car,
                objectImage = Res.drawable.icon_vehicle_cable_car,
                description = "Cable Car",
                audio = "audio_cable_car.mp3"
            ), CommonItem(
                letter = "41",
                letterImage = Res.drawable.icon_vehicle_skateboard,
                objectImage = Res.drawable.icon_vehicle_skateboard,
                description = "Skateboard",
                audio = "audio_skateboard.mp3"
            ), CommonItem(
                letter = "42",
                letterImage = Res.drawable.icon_vehicle_tricycle,
                objectImage = Res.drawable.icon_vehicle_tricycle,
                description = "Tricycle",
                audio = "audio_tricycle.mp3"
            ), CommonItem(
                letter = "43",
                letterImage = Res.drawable.icon_vehicle_race_car,
                objectImage = Res.drawable.icon_vehicle_race_car,
                description = "Race Car",
                audio = "audio_race_car.mp3"
            ), CommonItem(
                letter = "44",
                letterImage = Res.drawable.icon_vehicle_pickup_truck,
                objectImage = Res.drawable.icon_vehicle_pickup_truck,
                description = "Pickup Truck",
                audio = "audio_pickup_truck.mp3"
            ), CommonItem(
                letter = "45",
                letterImage = Res.drawable.icon_vehicle_camper_van,
                objectImage = Res.drawable.icon_vehicle_camper_van,
                description = "Camper Van",
                audio = "audio_camper_van.mp3"
            )
        )
    )

    private val audioPlayer = injectedAudioPlayer ?: getAudioPlayer()
    private var playbackJob: Job? = null

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying = _isPlaying.asStateFlow()

    val birdList = _birdList.asStateFlow()
    val fruitsList = _fruitsList.asStateFlow()
    val vehicleList = _vehiclesList.asStateFlow()
    val bodyPartsList = _bodyPartsList.asStateFlow()
    val professionalsList = _professionalsList.asStateFlow()
    val dinosaursList = _dinosaursList.asStateFlow()

    private val _currentBirdIndex = MutableStateFlow(0)
    private val _currentFruitIndex = MutableStateFlow(0)
    private val _currentVehicleIndex = MutableStateFlow(0)
    private val _currentBodyPartsIndex = MutableStateFlow(0)
    private val _currentProfessionalsIndex = MutableStateFlow(0)
    private val _currentDinosaursIndex = MutableStateFlow(0)

    val currentBirdIndex = _currentBirdIndex.asStateFlow()
    val currentFruitIndex = _currentFruitIndex.asStateFlow()
    val currentVehicleIndex = _currentVehicleIndex.asStateFlow()
    val currentBodyPartsIndex = _currentBodyPartsIndex.asStateFlow()
    val currentProfessionalsIndex = _currentProfessionalsIndex.asStateFlow()
    val currentDinosaursIndex = _currentDinosaursIndex.asStateFlow()

    private val _completedCategory = MutableStateFlow<String?>(null)
    val completedCategory = _completedCategory.asStateFlow()

    private val appSettings: StateFlow<AppSettings> =
        settingsRepository?.settings?.stateIn(viewModelScope, SharingStarted.Eagerly, AppSettings())
            ?: MutableStateFlow(AppSettings())

    init {
        audioPlayer.preload(_birdList.value.mapNotNull { it.audio })
        audioPlayer.preload(_fruitsList.value.mapNotNull { it.audio })
        audioPlayer.preload(_vehiclesList.value.mapNotNull { it.audio })
        audioPlayer.preload(_bodyPartsList.value.mapNotNull { it.audio })
        audioPlayer.preload(_professionalsList.value.mapNotNull { it.audio })
        audioPlayer.preload(_dinosaursList.value.mapNotNull { it.audio })

        audioPlayer.onPlaybackComplete {
            _isPlaying.value = false
        }
    }

    fun playInitialAudio(category: String) {
        if (!appSettings.value.autoPlayEnabled) return
        playCurrentItemAudio(category)
    }

    private fun playCurrentItemAudio(category: String) {
        if (!appSettings.value.soundEnabled) return
        if (appSettings.value.quietModeEnabled) return

        val (audioFile, activityId) = when (category) {
            CategoryConstants.BIRDS -> birdList.value.getOrNull(_currentBirdIndex.value)
                ?.let { it.audio to it.description }

            CategoryConstants.FRUITS -> fruitsList.value.getOrNull(_currentFruitIndex.value)
                ?.let { it.audio to it.description }

            CategoryConstants.VEHICLE -> vehicleList.value.getOrNull(_currentVehicleIndex.value)
                ?.let { it.audio to it.description }

            CategoryConstants.BODY_PARTS -> bodyPartsList.value.getOrNull(_currentBodyPartsIndex.value)
                ?.let { it.audio to it.description }

            CategoryConstants.PROFESSIONALS -> professionalsList.value.getOrNull(_currentProfessionalsIndex.value)
                ?.let { it.audio to it.description }

            CategoryConstants.DINOSAURS -> dinosaursList.value.getOrNull(_currentDinosaursIndex.value)
                ?.let { it.audio to it.description }

            else -> null
        } ?: (null to null)

        audioFile?.let {
            _isPlaying.value = true
            audioPlayer.play(it, interruptCurrent = true)
            activityId?.let { id -> recordProgress(id, category, false) }
        }
    }

    fun nextItem(category: String) {
        stopAudio()
        var completed = false
        when (category) {
            CategoryConstants.BIRDS -> if (_currentBirdIndex.value < birdList.value.size - 1) _currentBirdIndex.value++ else completed = true

            CategoryConstants.FRUITS -> if (_currentFruitIndex.value < fruitsList.value.size - 1) _currentFruitIndex.value++ else completed = true

            CategoryConstants.VEHICLE -> if (_currentVehicleIndex.value < vehicleList.value.size - 1) _currentVehicleIndex.value++ else completed = true

            CategoryConstants.BODY_PARTS -> if (_currentBodyPartsIndex.value < bodyPartsList.value.size - 1) _currentBodyPartsIndex.value++ else completed = true

            CategoryConstants.PROFESSIONALS -> if (_currentProfessionalsIndex.value < professionalsList.value.size - 1) _currentProfessionalsIndex.value++ else completed = true

            CategoryConstants.DINOSAURS -> if (_currentDinosaursIndex.value < dinosaursList.value.size - 1) _currentDinosaursIndex.value++ else completed = true
        }

        if (completed) {
            _completedCategory.value = category
            recordProgress("${category.uppercase()}_COMPLETE", category, true)
        } else {
            playCurrentItemAudio(category)
        }
    }

    fun restartCategory(category: String) {
        stopAudio()
        _completedCategory.value = null
        when (category) {
            CategoryConstants.BIRDS -> _currentBirdIndex.value = 0
            CategoryConstants.FRUITS -> _currentFruitIndex.value = 0
            CategoryConstants.VEHICLE -> _currentVehicleIndex.value = 0
            CategoryConstants.BODY_PARTS -> _currentBodyPartsIndex.value = 0
            CategoryConstants.PROFESSIONALS -> _currentProfessionalsIndex.value = 0
            CategoryConstants.DINOSAURS -> _currentDinosaursIndex.value = 0
        }
        playCurrentItemAudio(category)
    }

    fun clearCompletion(category: String) {
        stopAudio()
        _completedCategory.value = null
        when (category) {
            CategoryConstants.BIRDS -> _currentBirdIndex.value = 0
            CategoryConstants.FRUITS -> _currentFruitIndex.value = 0
            CategoryConstants.VEHICLE -> _currentVehicleIndex.value = 0
            CategoryConstants.BODY_PARTS -> _currentBodyPartsIndex.value = 0
            CategoryConstants.PROFESSIONALS -> _currentProfessionalsIndex.value = 0
            CategoryConstants.DINOSAURS -> _currentDinosaursIndex.value = 0
        }
    }

    fun previousItem(category: String) {
        stopAudio()
        when (category) {
            CategoryConstants.BIRDS -> if (_currentBirdIndex.value > 0) _currentBirdIndex.value--
            CategoryConstants.FRUITS -> if (_currentFruitIndex.value > 0) _currentFruitIndex.value--
            CategoryConstants.VEHICLE -> if (_currentVehicleIndex.value > 0) _currentVehicleIndex.value--
            CategoryConstants.BODY_PARTS -> if (_currentBodyPartsIndex.value > 0) _currentBodyPartsIndex.value--
            CategoryConstants.PROFESSIONALS -> if (_currentProfessionalsIndex.value > 0) _currentProfessionalsIndex.value--
            CategoryConstants.DINOSAURS -> if (_currentDinosaursIndex.value > 0) _currentDinosaursIndex.value--
        }
        playCurrentItemAudio(category)
    }

    fun stopAudio() {
        playbackJob?.cancel()
        playbackJob = null
        try {
            audioPlayer.stop()
        } catch (e: Exception) {
        }
        _isPlaying.value = false
    }

    fun toggleAudioPlayback(audioFile: String) {
        if (!appSettings.value.soundEnabled) return
        if (appSettings.value.quietModeEnabled) return

        _isPlaying.value = true
        audioPlayer.play(audioFile, interruptCurrent = true)
        recordProgress(audioFile, "Common", false)
    }

    private fun recordProgress(activityId: String, category: String, completed: Boolean) {
        viewModelScope.launch {
            progressRepository?.recordActivity(activityId, category, completed)
        }
    }

    override fun onCleared() {
        super.onCleared()
        stopAudio()
    }
}
