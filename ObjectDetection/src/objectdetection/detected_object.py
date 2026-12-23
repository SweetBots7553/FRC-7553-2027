import json


class ObjectDetected:

    def __init__(
        self,
        obj_name: str,
        position: tuple[float, float, float],
        id: int,
        weight: float,
        april_tag: bool,
    ) -> None:
        self.object_name = obj_name
        self.position = position
        self.is_april_tag = april_tag
        self.id = id
        self.weight = weight

    def post(self) -> str:

        # x and y return in meters

        data = {
            f"{self.object_name}": {
                "position": self.position,
                "is_april_tag": self.is_april_tag,
                "id": self.id,
                "weight": self.weight,
            }
        }

        return json.dumps(data)
